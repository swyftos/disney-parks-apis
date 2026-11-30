package p004i1;

import a0.h0;
import a0.o;
import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.foundation.layout.z3;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.core.app.NotificationCompat;
import h2.e;
import j1.a2;
import j1.b2;
import j1.e1;
import j1.f1;
import j1.x;
import j2.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import m1.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.C0305u0;
import p001d0.e2;
import p001d0.j1;
import p001d0.v0;
import p002g3.d0;
import p002g3.g0;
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
import x3.b;
import x3.r;

/* JADX INFO: renamed from: i1.f9, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¼\u0001\u0010\u001b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\r2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aë\u0001\u0010)\u001a\u00020\u0001*\u00020\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00002\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0019H\u0001¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010-\u001a\u00020\u001f*\u00020+2\u0006\u0010,\u001a\u00020\u001fH\u0002¢\u0006\u0004\b-\u0010.\u001a\u001b\u0010/\u001a\u00020\u001f*\u00020+2\u0006\u0010,\u001a\u00020\u001fH\u0002¢\u0006\u0004\b/\u0010.\u001a/\u00103\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\t2\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\t0\u0017H\u0007¢\u0006\u0004\b3\u00104\u001a5\u00108\u001a\u00020\u00012\u0006\u00105\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0003¢\u0006\u0004\b8\u00109\"\u0014\u0010<\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;\"\u0014\u0010>\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;\"\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D²\u0006\f\u0010C\u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/e;", "modifier", "Li1/gd;", "sheetState", "Lx3/h;", "sheetMaxWidth", "", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "tonalElevation", "scrimColor", "dragHandle", "Landroidx/compose/foundation/layout/u3;", "contentWindowInsets", "Li1/o9;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/ExtensionFunctionType;", "content", "s", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Li1/gd;FZLandroidx/compose/ui/graphics/x1;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Li1/o9;Lkotlin/jvm/functions/Function3;Ln1/m;III)V", "Landroidx/compose/foundation/layout/v;", "La0/b;", "", "La0/o;", "predictiveBackProgress", "Lkotlinx/coroutines/p0;", "scope", "animateToDismiss", "Lkotlin/ParameterName;", "name", "velocity", "settleToDismiss", "t", "(Landroidx/compose/foundation/layout/v;La0/b;Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Li1/gd;FZLandroidx/compose/ui/graphics/x1;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Ln1/m;III)V", "Landroidx/compose/ui/graphics/x0;", NotificationCompat.CATEGORY_PROGRESS, "R", "(Landroidx/compose/ui/graphics/x0;F)F", "S", "skipPartiallyExpanded", "Li1/id;", "confirmValueChange", "T", "(ZLkotlin/jvm/functions/Function1;Ln1/m;II)Li1/gd;", "color", "visible", "dismissEnabled", "H", "(JLkotlin/jvm/functions/Function0;ZZLn1/m;I)V", "a", "F", "PredictiveBackMaxScaleXDistance", "b", "PredictiveBackMaxScaleYDistance", "Landroidx/compose/ui/graphics/f2;", "c", "J", "PredictiveBackChildTransformOrigin", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,557:1\n113#2:558\n113#2:609\n113#2:683\n113#2:684\n1282#3,6:559\n1282#3,3:572\n1285#3,3:576\n1282#3,6:579\n1282#3,6:585\n1282#3,6:591\n1282#3,6:597\n1282#3,6:603\n1282#3,6:611\n1282#3,6:617\n1282#3,6:623\n1282#3,6:629\n1282#3,6:635\n1282#3,6:647\n1282#3,6:655\n1282#3,6:661\n1282#3,6:667\n607#4:565\n604#4,6:566\n605#5:575\n186#6:610\n264#6:654\n57#7:641\n61#7:644\n61#7:679\n60#8:642\n70#8:645\n90#8:674\n90#8:676\n90#8:678\n70#8:680\n22#9:643\n22#9:646\n22#9:681\n635#10:653\n59#11:673\n59#11:675\n59#11:677\n85#12:682\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n*L\n132#1:558\n231#1:609\n554#1:683\n555#1:684\n145#1:559,6\n150#1:572,3\n150#1:576,3\n151#1:579,6\n162#1:585,6\n168#1:591,6\n173#1:597,6\n213#1:603,6\n285#1:611,6\n295#1:617,6\n332#1:623,6\n334#1:629,6\n339#1:635,6\n501#1:647,6\n526#1:655,6\n527#1:661,6\n538#1:667,6\n150#1:565\n150#1:566,6\n150#1:575\n274#1:610\n523#1:654\n439#1:641\n448#1:644\n341#1:679\n439#1:642\n448#1:645\n302#1:674\n306#1:676\n307#1:678\n341#1:680\n439#1:643\n448#1:646\n341#1:681\n517#1:653\n302#1:673\n306#1:675\n307#1:677\n519#1:682\n*E\n"})
public final class C0306f9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f12711a = x3.h.h(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f12712b = x3.h.h(24);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f12713c = g2.a(0.5f, 0.0f);

    /* JADX INFO: renamed from: i1.f9$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<p008n1.m, Integer, u3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f12714a = new a();

        a() {
        }

        public final u3 a(p008n1.m mVar, int i6) {
            mVar.s(-511854661);
            if (w.P()) {
                w.Y(-511854661, i6, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:134)");
            }
            u3 u3VarM = l0.f13562a.m(mVar, 6);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return u3VarM;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((p008n1.m) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: i1.f9$b */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$1", f = "ModalBottomSheet.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12715o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ a0.b<Float, o> f12716p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0.b<Float, o> bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f12716p = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f12716p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12715o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, o> bVar = this.f12716p;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                this.f12715o = 1;
                if (a0.b.g(bVar, fBoxFloat, null, null, null, this, 14, null) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: i1.f9$c */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$2", f = "ModalBottomSheet.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12717o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ gd f12718p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(gd gdVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f12718p = gdVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f12718p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12717o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                gd gdVar = this.f12718p;
                this.f12717o = 1;
                if (gdVar.q(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: i1.f9$d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$3", f = "ModalBottomSheet.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12719o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ gd f12720p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(gd gdVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f12720p = gdVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f12720p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12719o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                gd gdVar = this.f12720p;
                this.f12719o = 1;
                if (gdVar.o(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: i1.f9$e */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheet$4\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,557:1\n1282#2,6:558\n70#3:564\n67#3,9:565\n77#3:604\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n347#5,9:580\n356#5,3:600\n4206#6,6:592\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheet$4\n*L\n186#1:558,6\n186#1:564\n186#1:565,9\n186#1:604\n186#1:574,6\n186#1:589,3\n186#1:598,2\n186#1:603\n186#1:580,9\n186#1:600,3\n186#1:592,6\n*E\n"})
    static final class e implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f12721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f12722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ gd f12723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o9 f12724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a0.b<Float, o> f12725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f12726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f12727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f12728h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f12729i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f12730j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ x1 f12731k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f12732l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f12733m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ float f12734n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f12735o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, u3> f12736p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function3<f0, p008n1.m, Integer, Unit> f12737q;

        /* JADX WARN: Multi-variable type inference failed */
        e(long j6, Function0<Unit> function0, gd gdVar, o9 o9Var, a0.b<Float, o> bVar, p0 p0Var, Function1<? super Float, Unit> function1, androidx.compose.ui.e eVar, float f6, boolean z5, x1 x1Var, long j7, long j8, float f7, Function2<? super p008n1.m, ? super Integer, Unit> function2, Function2<? super p008n1.m, ? super Integer, ? extends u3> function3, Function3<? super f0, ? super p008n1.m, ? super Integer, Unit> function4) {
            this.f12721a = j6;
            this.f12722b = function0;
            this.f12723c = gdVar;
            this.f12724d = o9Var;
            this.f12725e = bVar;
            this.f12726f = p0Var;
            this.f12727g = function1;
            this.f12728h = eVar;
            this.f12729i = f6;
            this.f12730j = z5;
            this.f12731k = x1Var;
            this.f12732l = j7;
            this.f12733m = j8;
            this.f12734n = f7;
            this.f12735o = function2;
            this.f12736p = function3;
            this.f12737q = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(g0 g0Var) {
            d0.F0(g0Var, true);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1010026864, i6, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:185)");
            }
            androidx.compose.ui.e eVarA = a4.a(i3.f(androidx.compose.ui.e.INSTANCE, 0.0f, 1, null));
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.g9
                    public final Object invoke(Object obj) {
                        return C0306f9.e.c((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = u.f(eVarA, false, (Function1) objN, 1, null);
            long j6 = this.f12721a;
            Function0<Unit> function0 = this.f12722b;
            gd gdVar = this.f12723c;
            o9 o9Var = this.f12724d;
            a0.b<Float, o> bVar = this.f12725e;
            p0 p0Var = this.f12726f;
            Function1<Float, Unit> function1 = this.f12727g;
            androidx.compose.ui.e eVar = this.f12728h;
            float f6 = this.f12729i;
            boolean z5 = this.f12730j;
            x1 x1Var = this.f12731k;
            long j7 = this.f12732l;
            long j8 = this.f12733m;
            float f7 = this.f12734n;
            Function2<p008n1.m, Integer, Unit> function2 = this.f12735o;
            Function2<p008n1.m, Integer, u3> function3 = this.f12736p;
            Function3<f0, p008n1.m, Integer, Unit> function4 = this.f12737q;
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            C0306f9.H(j6, function0, gdVar.n() != id.Hidden, o9Var.getShouldDismissOnClickOutside(), mVar, 0);
            C0306f9.t(wVar, bVar, p0Var, function0, function1, eVar, gdVar, f6, z5, x1Var, j7, j8, f7, function2, function3, function4, mVar, (a0.b.f29o << 3) | 6, 0, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: i1.f9$f */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5$1", f = "ModalBottomSheet.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12738o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ gd f12739p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(gd gdVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f12739p = gdVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f12739p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12738o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                gd gdVar = this.f12739p;
                this.f12738o = 1;
                if (gdVar.w(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: i1.f9$g */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12740o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ gd f12741p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(gd gdVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f12741p = gdVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f12741p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12740o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                gd gdVar = this.f12741p;
                this.f12740o = 1;
                if (gdVar.o(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: i1.f9$h */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12742o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ gd f12743p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f12744q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(gd gdVar, float f6, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f12743p = gdVar;
            this.f12744q = f6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f12743p, this.f12744q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12742o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                gd gdVar = this.f12743p;
                float f6 = this.f12744q;
                this.f12742o = 1;
                if (gdVar.v(f6, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: i1.f9$i */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i implements Function2<p008n1.m, Integer, u3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f12745a = new i();

        i() {
        }

        public final u3 a(p008n1.m mVar, int i6) {
            mVar.s(1023699493);
            if (w.P()) {
                w.Y(1023699493, i6, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:270)");
            }
            u3 u3VarM = l0.f13562a.m(mVar, 6);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return u3VarM;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((p008n1.m) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: i1.f9$j */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", f = "ModalBottomSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12746o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ float f12747p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f12748q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(Function1<? super Float, Unit> function1, Continuation<? super j> continuation) {
            super(3, continuation);
            this.f12748q = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((p0) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f12746o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f12748q.invoke(Boxing.boxFloat(this.f12747p));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, float f6, Continuation<? super Unit> continuation) {
            j jVar = new j(this.f12748q, continuation);
            jVar.f12747p = f6;
            return jVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: i1.f9$k */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,557:1\n1282#2,6:558\n87#3:564\n84#3,9:565\n94#3:607\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:606\n347#5,9:580\n356#5:600\n357#5,2:604\n4206#6,6:592\n192#7:601\n195#7:602\n198#7:603\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7\n*L\n363#1:558,6\n360#1:564\n360#1:565,9\n360#1:607\n360#1:574,6\n360#1:589,3\n360#1:598,2\n360#1:606\n360#1:580,9\n360#1:600\n360#1:604,2\n360#1:592,6\n380#1:601\n381#1:602\n382#1:603\n*E\n"})
    static final class k implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, u3> f12749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0.b<Float, o> f12750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ gd f12751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f12752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<f0, p008n1.m, Integer, Unit> f12753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f12754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p0 f12755g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f12756h;

        /* JADX INFO: renamed from: i1.f9$k$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7$2$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,557:1\n1282#2,6:558\n1282#2,6:564\n70#3:570\n67#3,9:571\n77#3:610\n79#4,6:580\n86#4,3:595\n89#4,2:604\n93#4:609\n347#5,9:586\n356#5,3:606\n4206#6,6:598\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7$2$1\n*L\n386#1:558,6\n393#1:564,6\n384#1:570\n384#1:571,9\n384#1:610\n384#1:580,6\n384#1:595,3\n384#1:604,2\n384#1:609\n384#1:586,9\n384#1:606,3\n384#1:598,6\n*E\n"})
        static final class a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ gd f12757a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f12758b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p0 f12759c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f12760d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f12761e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f12762f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f12763g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function2<p008n1.m, Integer, Unit> f12764h;

            /* JADX INFO: renamed from: i1.f9$k$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {389}, m = "invokeSuspend", n = {}, s = {})
            static final class C0176a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f12765o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ gd f12766p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0176a(gd gdVar, Continuation<? super C0176a> continuation) {
                    super(2, continuation);
                    this.f12766p = gdVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0176a(this.f12766p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f12765o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        gd gdVar = this.f12766p;
                        this.f12765o = 1;
                        if (gdVar.g(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: i1.f9$k$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2", f = "ModalBottomSheet.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f12767o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ gd f12768p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(gd gdVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f12768p = gdVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f12768p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f12767o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        gd gdVar = this.f12768p;
                        this.f12767o = 1;
                        if (gdVar.w(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: i1.f9$k$a$c */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$2$1$1$2$1", f = "ModalBottomSheet.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
            static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f12769o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ gd f12770p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(gd gdVar, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f12770p = gdVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f12770p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f12769o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        gd gdVar = this.f12770p;
                        this.f12769o = 1;
                        if (gdVar.g(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: i1.f9$k$a$d */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$2$1$1$3$1", f = "ModalBottomSheet.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
            static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f12771o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ gd f12772p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(gd gdVar, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f12772p = gdVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f12772p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f12771o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        gd gdVar = this.f12772p;
                        this.f12771o = 1;
                        if (gdVar.q(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: i1.f9$k$a$e */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public /* synthetic */ class e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f12773a;

                static {
                    int[] iArr = new int[id.values().length];
                    try {
                        iArr[id.Expanded.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[id.PartiallyExpanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f12773a = iArr;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(gd gdVar, Function0<Unit> function0, p0 p0Var, boolean z5, String str, String str2, String str3, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
                this.f12757a = gdVar;
                this.f12758b = function0;
                this.f12759c = p0Var;
                this.f12760d = z5;
                this.f12761e = str;
                this.f12762f = str2;
                this.f12763g = str3;
                this.f12764h = function2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit g(gd gdVar, Function0 function0, p0 p0Var) {
                int i6 = e.f12773a[gdVar.i().ordinal()];
                if (i6 == 1) {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                } else if (i6 != 2) {
                    kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(gdVar, null), 3, (Object) null);
                } else {
                    kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0176a(gdVar, null), 3, (Object) null);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit h(boolean z5, final gd gdVar, String str, String str2, String str3, final Function0 function0, final p0 p0Var, g0 g0Var) {
                if (z5) {
                    d0.l(g0Var, str, new Function0() { // from class: i1.k9
                        public final Object invoke() {
                            return Boolean.valueOf(C0306f9.k.a.i(function0));
                        }
                    });
                    if (gdVar.i() == id.PartiallyExpanded) {
                        d0.o(g0Var, str2, new Function0() { // from class: i1.l9
                            public final Object invoke() {
                                return Boolean.valueOf(C0306f9.k.a.j(gdVar, p0Var, gdVar));
                            }
                        });
                    } else if (gdVar.k()) {
                        d0.d(g0Var, str3, new Function0() { // from class: i1.m9
                            public final Object invoke() {
                                return Boolean.valueOf(C0306f9.k.a.k(gdVar, p0Var));
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean i(Function0 function0) {
                function0.invoke();
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean j(gd gdVar, p0 p0Var, gd gdVar2) {
                if (!((Boolean) gdVar.h().s().invoke(id.Expanded)).booleanValue()) {
                    return true;
                }
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(gdVar2, null), 3, (Object) null);
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean k(gd gdVar, p0 p0Var) {
                if (!((Boolean) gdVar.h().s().invoke(id.PartiallyExpanded)).booleanValue()) {
                    return true;
                }
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(gdVar, null), 3, (Object) null);
                return true;
            }

            public final void f(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(2000500644, i6, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.kt:383)");
                }
                androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                boolean zChanged = mVar.changed(this.f12757a) | mVar.changed(this.f12758b) | mVar.P(this.f12759c);
                final gd gdVar = this.f12757a;
                final Function0<Unit> function0 = this.f12758b;
                final p0 p0Var = this.f12759c;
                Object objN = mVar.N();
                if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function0() { // from class: i1.i9
                        public final Object invoke() {
                            return C0306f9.k.a.g(gdVar, function0, p0Var);
                        }
                    };
                    mVar.G(objN);
                }
                androidx.compose.ui.e eVarH = z.h(companion, false, null, null, (Function0) objN, 7, null);
                boolean zT = mVar.t(this.f12760d) | mVar.changed(this.f12757a) | mVar.changed(this.f12761e) | mVar.changed(this.f12758b) | mVar.changed(this.f12762f) | mVar.P(this.f12759c) | mVar.changed(this.f12763g);
                final boolean z5 = this.f12760d;
                final gd gdVar2 = this.f12757a;
                final String str = this.f12761e;
                final String str2 = this.f12762f;
                final String str3 = this.f12763g;
                final Function0<Unit> function1 = this.f12758b;
                final p0 p0Var2 = this.f12759c;
                Object objN2 = mVar.N();
                if (zT || objN2 == p008n1.m.INSTANCE.a()) {
                    Function1 function2 = new Function1() { // from class: i1.j9
                        public final Object invoke(Object obj) {
                            return C0306f9.k.a.h(z5, gdVar2, str, str2, str3, function1, p0Var2, (g0) obj);
                        }
                    };
                    mVar.G(function2);
                    objN2 = function2;
                }
                androidx.compose.ui.e eVarE = u.e(eVarH, true, (Function1) objN2);
                Function2<p008n1.m, Integer, Unit> function3 = this.f12764h;
                x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarE);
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
                p008n1.m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, companion2.e());
                z4.b(mVarA, i0VarF, companion2.g());
                Function2<z2.g, Integer, Unit> function2B = companion2.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE2, companion2.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                function3.invoke(mVar, 0);
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                f((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        k(Function2<? super p008n1.m, ? super Integer, ? extends u3> function2, a0.b<Float, o> bVar, gd gdVar, Function2<? super p008n1.m, ? super Integer, Unit> function3, Function3<? super f0, ? super p008n1.m, ? super Integer, Unit> function4, Function0<Unit> function0, p0 p0Var, boolean z5) {
            this.f12749a = function2;
            this.f12750b = bVar;
            this.f12751c = gdVar;
            this.f12752d = function3;
            this.f12753e = function4;
            this.f12754f = function0;
            this.f12755g = p0Var;
            this.f12756h = z5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(a0.b bVar, x0 x0Var) {
            float fFloatValue = ((Number) bVar.n()).floatValue();
            float fR = C0306f9.R(x0Var, fFloatValue);
            float fS = C0306f9.S(x0Var, fFloatValue);
            x0Var.D(fS == 0.0f ? 1.0f : fR / fS);
            x0Var.e0(C0306f9.f12713c);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(728743275, i6, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:359)");
            }
            androidx.compose.ui.e eVarG = z3.g(i3.h(androidx.compose.ui.e.INSTANCE, 0.0f, 1, null), (u3) this.f12749a.invoke(mVar, 0));
            boolean zP = mVar.P(this.f12750b);
            final a0.b<Float, o> bVar = this.f12750b;
            Object objN = mVar.N();
            if (zP || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.h9
                    public final Object invoke(Object obj) {
                        return C0306f9.k.c(bVar, (x0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = p0.f(w0.a(eVarG, (Function1) objN), this.f12751c);
            Function2<p008n1.m, Integer, Unit> function2 = this.f12752d;
            Function3<f0, p008n1.m, Integer, Unit> function3 = this.f12753e;
            gd gdVar = this.f12751c;
            Function0<Unit> function0 = this.f12754f;
            p0 p0Var = this.f12755g;
            boolean z5 = this.f12756h;
            x2.d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.f3631a.k(), b2.e.INSTANCE.k(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.f3565a;
            if (function2 != null) {
                mVar.s(1352934765);
                a2.Companion companion2 = a2.INSTANCE;
                bd.g(g0Var, v.e(2000500644, true, new a(gdVar, function0, p0Var, z5, b2.b(a2.a(wa.m3c_bottom_sheet_dismiss_description), mVar, 0), b2.b(a2.a(wa.m3c_bottom_sheet_expand_description), mVar, 0), b2.b(a2.a(wa.m3c_bottom_sheet_collapse_description), mVar, 0), function2), mVar, 54), mVar, 54);
                mVar.q();
            } else {
                mVar.s(1356009965);
                mVar.q();
            }
            function3.invoke(g0Var, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: i1.f9$l */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f12774a;

        l(Function0<Unit> function0) {
            this.f12774a = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(Function0 function0, h2.e eVar) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final Function0<Unit> function0 = this.f12774a;
            Object objK = e2.k(j0Var, null, null, null, new Function1() { // from class: i1.n9
                public final Object invoke(Object obj) {
                    return C0306f9.l.b(function0, (e) obj);
                }
            }, continuation, 7, null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: i1.f9$m */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12775a;

        static {
            int[] iArr = new int[id.values().length];
            try {
                iArr[id.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[id.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[id.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12775a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(gd gdVar, p0 p0Var, a0.b bVar, final Function0 function0) {
        if (gdVar.i() == id.Expanded && gdVar.k()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(bVar, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(gdVar, null), 3, (Object) null);
        } else {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(gdVar, null), 3, (Object) null).invokeOnCompletion(new Function1() { // from class: i1.c9
                public final Object invoke(Object obj) {
                    return C0306f9.B(function0, (Throwable) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(Function0 function0, Throwable th) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(Function0 function0, androidx.compose.ui.e eVar, gd gdVar, float f6, boolean z5, x1 x1Var, long j6, long j7, float f7, long j8, Function2 function2, Function2 function3, o9 o9Var, Function3 function4, int i6, int i7, int i8, p008n1.m mVar, int i9) {
        s(function0, eVar, gdVar, f6, z5, x1Var, j6, j7, f7, j8, function2, function3, o9Var, function4, mVar, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(final gd gdVar, p0 p0Var, final Function0 function0) {
        if (((Boolean) gdVar.h().s().invoke(id.Hidden)).booleanValue()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new g(gdVar, null), 3, (Object) null).invokeOnCompletion(new Function1() { // from class: i1.b9
                public final Object invoke(Object obj) {
                    return C0306f9.E(gdVar, function0, (Throwable) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(gd gdVar, Function0 function0, Throwable th) {
        if (!gdVar.p()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(p0 p0Var, final gd gdVar, final Function0 function0, float f6) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new h(gdVar, f6, null), 3, (Object) null).invokeOnCompletion(new Function1() { // from class: i1.d9
            public final Object invoke(Object obj) {
                return C0306f9.G(gdVar, function0, (Throwable) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(gd gdVar, Function0 function0, Throwable th) {
        if (!gdVar.p()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(final long j6, final Function0<Unit> function0, final boolean z5, final boolean z6, p008n1.m mVar, final int i6) {
        int i7;
        int i8;
        androidx.compose.ui.e eVarE;
        p008n1.m mVarA = mVar.A(-391613911);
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
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.t(z6) ? 2048 : 1024;
        }
        if (mVarA.e((i7 & 1171) != 1170, i7 & 1)) {
            if (w.P()) {
                w.Y(-391613911, i7, -1, "androidx.compose.material3.Scrim (ModalBottomSheet.kt:514)");
            }
            if (j6 != 16) {
                mVarA.s(-1438582326);
                int i9 = i7;
                final v4<Float> v4VarE = a0.e.e(z5 ? 1.0f : 0.0f, s9.b(b0.DefaultEffects, mVarA, 6), 0.0f, null, null, mVarA, 0, 28);
                a2.Companion companion = a2.INSTANCE;
                final String strB = b2.b(a2.a(b2.m.close_sheet), mVarA, 0);
                if (z6) {
                    mVarA.s(-1438283579);
                    androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                    int i10 = i9 & 112;
                    boolean z7 = i10 == 32;
                    Object objN = mVarA.N();
                    if (z7 || objN == p008n1.m.INSTANCE.a()) {
                        objN = new l(function0);
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarC = t0.c(companion2, function0, (PointerInputEventHandler) objN);
                    boolean zChanged = (i10 == 32) | mVarA.changed(strB);
                    Object objN2 = mVarA.N();
                    if (zChanged || objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = new Function1() { // from class: i1.e9
                            public final Object invoke(Object obj) {
                                return C0306f9.J(strB, function0, (g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    i8 = 1;
                    eVarE = u.e(eVarC, true, (Function1) objN2);
                    mVarA.q();
                } else {
                    i8 = 1;
                    mVarA.s(-1437857391);
                    mVarA.q();
                    eVarE = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarThen = i3.f(androidx.compose.ui.e.INSTANCE, 0.0f, i8, null).then(eVarE);
                int i11 = (mVarA.changed(v4VarE) ? 1 : 0) | ((i9 & 14) == 4 ? i8 : 0);
                Object objN3 = mVarA.N();
                if (i11 != 0 || objN3 == p008n1.m.INSTANCE.a()) {
                    objN3 = new Function1() { // from class: i1.o8
                        public final Object invoke(Object obj) {
                            return C0306f9.L(j6, v4VarE, (f) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                androidx.compose.foundation.w.b(eVarThen, (Function1) objN3, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-1437676103);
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
            w3VarC.a(new Function2() { // from class: i1.p8
                public final Object invoke(Object obj, Object obj2) {
                    return C0306f9.M(j6, function0, z5, z6, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float I(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(String str, final Function0 function0, g0 g0Var) {
        d0.G0(g0Var, 1.0f);
        d0.f0(g0Var, str);
        d0.C(g0Var, null, new Function0() { // from class: i1.v8
            public final Object invoke() {
                return Boolean.valueOf(C0306f9.K(function0));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(long j6, v4 v4Var, j2.f fVar) {
        j2.f.O1(fVar, j6, 0L, 0L, RangesKt.coerceIn(I(v4Var), 0.0f, 1.0f), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(long j6, Function0 function0, boolean z5, boolean z6, int i6, p008n1.m mVar, int i7) {
        H(j6, function0, z5, z6, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R(x0 x0Var, float f6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x0Var.getSize() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (z3.c.b(0.0f, Math.min(x0Var.T1(f12711a), fIntBitsToFloat), f6) / fIntBitsToFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float S(x0 x0Var, float f6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x0Var.getSize() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (z3.c.b(0.0f, Math.min(x0Var.T1(f12712b), fIntBitsToFloat), f6) / fIntBitsToFloat);
    }

    @NotNull
    public static final gd T(boolean z5, @Nullable Function1<? super id, Boolean> function1, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            z5 = false;
        }
        boolean z6 = z5;
        if ((i7 & 2) != 0) {
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.n8
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C0306f9.U((id) obj));
                    }
                };
                mVar.G(objN);
            }
            function1 = (Function1) objN;
        }
        Function1<? super id, Boolean> function2 = function1;
        if (w.P()) {
            w.Y(-778250030, i6, -1, "androidx.compose.material3.rememberModalBottomSheetState (ModalBottomSheet.kt:502)");
        }
        gd gdVarK = bd.k(z6, function2, id.Hidden, false, 0.0f, 0.0f, mVar, (i6 & 14) | 384 | (i6 & 112), 56);
        if (w.P()) {
            w.X();
        }
        return gdVarK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U(id idVar) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0123  */
    /* JADX WARN: Code duplicated, block: B:106:0x0127  */
    /* JADX WARN: Code duplicated, block: B:109:0x012d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0136  */
    /* JADX WARN: Code duplicated, block: B:112:0x013a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144  */
    /* JADX WARN: Code duplicated, block: B:115:0x0147  */
    /* JADX WARN: Code duplicated, block: B:117:0x014c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0156  */
    /* JADX WARN: Code duplicated, block: B:122:0x015a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x016e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0175  */
    /* JADX WARN: Code duplicated, block: B:133:0x0178  */
    /* JADX WARN: Code duplicated, block: B:135:0x017e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0186  */
    /* JADX WARN: Code duplicated, block: B:138:0x0189  */
    /* JADX WARN: Code duplicated, block: B:141:0x0190  */
    /* JADX WARN: Code duplicated, block: B:144:0x0199  */
    /* JADX WARN: Code duplicated, block: B:146:0x019e  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:154:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:161:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:163:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:185:0x0222 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x0224  */
    /* JADX WARN: Code duplicated, block: B:189:0x022b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0235  */
    /* JADX WARN: Code duplicated, block: B:192:0x023c  */
    /* JADX WARN: Code duplicated, block: B:194:0x023f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0244  */
    /* JADX WARN: Code duplicated, block: B:200:0x0253  */
    /* JADX WARN: Code duplicated, block: B:201:0x025f  */
    /* JADX WARN: Code duplicated, block: B:204:0x0265  */
    /* JADX WARN: Code duplicated, block: B:205:0x0272  */
    /* JADX WARN: Code duplicated, block: B:207:0x0276  */
    /* JADX WARN: Code duplicated, block: B:208:0x027c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0282  */
    /* JADX WARN: Code duplicated, block: B:212:0x028d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0291  */
    /* JADX WARN: Code duplicated, block: B:215:0x0298  */
    /* JADX WARN: Code duplicated, block: B:218:0x029e  */
    /* JADX WARN: Code duplicated, block: B:219:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:222:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:223:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:226:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:229:0x030d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0313  */
    /* JADX WARN: Code duplicated, block: B:237:0x032f  */
    /* JADX WARN: Code duplicated, block: B:239:0x0337  */
    /* JADX WARN: Code duplicated, block: B:242:0x0350  */
    /* JADX WARN: Code duplicated, block: B:245:0x035f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0365  */
    /* JADX WARN: Code duplicated, block: B:253:0x0376  */
    /* JADX WARN: Code duplicated, block: B:254:0x0378  */
    /* JADX WARN: Code duplicated, block: B:257:0x0380  */
    /* JADX WARN: Code duplicated, block: B:259:0x0386  */
    /* JADX WARN: Code duplicated, block: B:262:0x039a  */
    /* JADX WARN: Code duplicated, block: B:264:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:270:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:271:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:274:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:276:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:279:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:282:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:284:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:290:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:291:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:294:0x0406  */
    /* JADX WARN: Code duplicated, block: B:296:0x040c  */
    /* JADX WARN: Code duplicated, block: B:299:0x0456  */
    /* JADX WARN: Code duplicated, block: B:301:0x0460  */
    /* JADX WARN: Code duplicated, block: B:303:0x0466  */
    /* JADX WARN: Code duplicated, block: B:308:0x0471  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:310:0x0477  */
    /* JADX WARN: Code duplicated, block: B:312:0x048f  */
    /* JADX WARN: Code duplicated, block: B:315:0x049e  */
    /* JADX WARN: Code duplicated, block: B:317:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:320:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:322:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0114  */
    public static final void s(@NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @Nullable gd gdVar, float f6, boolean z5, @Nullable x1 x1Var, long j6, long j7, float f7, long j8, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable Function2<? super p008n1.m, ? super Integer, ? extends u3> function3, @Nullable o9 o9Var, @NotNull final Function3<? super f0, ? super p008n1.m, ? super Integer, Unit> function4, @Nullable p008n1.m mVar, final int i6, final int i7, final int i8) {
        int i9;
        androidx.compose.ui.e eVar2;
        final gd gdVarT;
        int i10;
        float f8;
        int i11;
        int i12;
        boolean z6;
        int i13;
        x1 x1VarH;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z7;
        p008n1.m mVar2;
        final long j9;
        final Function2<? super p008n1.m, ? super Integer, ? extends u3> function5;
        final o9 o9Var2;
        final float f9;
        final boolean z8;
        final androidx.compose.ui.e eVar3;
        final gd gdVar2;
        final x1 x1Var2;
        final long j10;
        final float f10;
        final long j11;
        final Function2<? super p008n1.m, ? super Integer, Unit> function6;
        w3 w3VarC;
        float fK;
        long jF;
        long jG;
        float fH;
        long j12;
        Function2<? super p008n1.m, ? super Integer, Unit> function2A;
        Function2<? super p008n1.m, ? super Integer, ? extends u3> function7;
        int i25;
        float f11;
        o9 o9Var3;
        float f12;
        Function2<? super p008n1.m, ? super Integer, ? extends u3> function8;
        long j13;
        boolean z9;
        androidx.compose.ui.e eVar4;
        x1 x1Var3;
        Function2<? super p008n1.m, ? super Integer, Unit> function9;
        long j14;
        long j15;
        final h0 h0VarB;
        final h0 h0VarB2;
        final h0 h0VarB3;
        int i26;
        boolean zP;
        Object objN;
        Object objN2;
        p008n1.m.Companion companion;
        final p0 p0Var;
        int i27;
        boolean z10;
        boolean z11;
        Object objN3;
        boolean z12;
        boolean z13;
        Object objN4;
        Object objN5;
        final a0.b bVar;
        boolean z14;
        boolean z15;
        Object objN6;
        boolean z16;
        Object objN7;
        int i28;
        int i29;
        int i30;
        int i31;
        p008n1.m mVarA = mVar.A(1904798512);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        int i32 = i8 & 2;
        if (i32 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i9 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i8 & 4) == 0) {
                    gdVarT = gdVar;
                    int i33 = mVarA.changed(gdVarT) ? 256 : 128;
                    i9 |= i33;
                } else {
                    gdVarT = gdVar;
                }
                i9 |= i33;
            } else {
                gdVarT = gdVar;
            }
            i10 = i8 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    f8 = f6;
                    if (mVarA.u(f8)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i9 |= i11;
                }
                i12 = i8 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i9 |= i13;
                    }
                    if ((i6 & 196608) == 0) {
                        x1VarH = x1Var;
                        if ((i8 & 32) == 0 || !mVarA.changed(x1VarH)) {
                            i31 = 65536;
                        } else {
                            i31 = 131072;
                        }
                        i9 |= i31;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i8 & 64) == 0 || !mVarA.x(j6)) {
                            i30 = 524288;
                        } else {
                            i30 = 1048576;
                        }
                        i9 |= i30;
                    }
                    if ((i6 & 12582912) == 0) {
                        int i34 = i9;
                        if ((i8 & 128) == 0 || !mVarA.x(j7)) {
                            i29 = 4194304;
                        } else {
                            i29 = 8388608;
                        }
                        i14 = i34 | i29;
                    } else {
                        i14 = i9;
                    }
                    i15 = i8 & 256;
                    if (i15 != 0) {
                        i14 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.u(f7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i14 |= i16;
                    }
                    if ((i6 & 805306368) != 0) {
                        if ((i8 & 512) == 0 || !mVarA.x(j8)) {
                            i28 = 268435456;
                        } else {
                            i28 = 536870912;
                        }
                        i14 |= i28;
                    }
                    i17 = i8 & 1024;
                    if (i17 != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function2)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i7 & 48) != 0) {
                        i18 |= ((i8 & 2048) == 0 || !mVarA.P(function3)) ? 16 : 32;
                    }
                    i20 = i18;
                    i21 = i8 & NotificationCompat.FLAG_BUBBLE;
                    if (i21 != 0) {
                        i23 = i20 | 384;
                    } else {
                        i22 = i20;
                        if ((i7 & 384) != 0) {
                            if (mVarA.changed(o9Var)) {
                                i24 = 256;
                            } else {
                                i24 = 128;
                            }
                            i22 |= i24;
                        }
                        i23 = i22;
                    }
                    if ((i8 & 8192) != 0) {
                        if ((i7 & 3072) == 0) {
                            i23 |= mVarA.P(function4) ? 2048 : 1024;
                        }
                        if ((i14 & 306783379) == 306783378 || (i23 & 1171) != 1170) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i14 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i32 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if ((i8 & 4) != 0) {
                                    i14 &= -897;
                                    gdVarT = T(false, null, mVarA, 0, 3);
                                }
                                if (i10 != 0) {
                                    fK = l0.f13562a.k();
                                } else {
                                    fK = f8;
                                }
                                if (i12 != 0) {
                                    z6 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    i14 &= -458753;
                                    x1VarH = l0.f13562a.h(mVarA, 6);
                                }
                                if ((i8 & 64) != 0) {
                                    jF = l0.f13562a.f(mVarA, 6);
                                    i14 &= -3670017;
                                } else {
                                    jF = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                    i14 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if (i15 != 0) {
                                    fH = x3.h.h(0);
                                } else {
                                    fH = f7;
                                }
                                if ((i8 & 512) != 0) {
                                    j12 = l0.f13562a.j(mVarA, 6);
                                    i14 &= -1879048193;
                                } else {
                                    j12 = j8;
                                }
                                if (i17 != 0) {
                                    function2A = j2.f13337a.a();
                                } else {
                                    function2A = function2;
                                }
                                if ((i8 & 2048) != 0) {
                                    function7 = a.f12714a;
                                    i23 &= -113;
                                } else {
                                    function7 = function3;
                                }
                                i25 = i23;
                                if (i21 != 0) {
                                    f11 = fK;
                                    o9Var3 = new o9(false, false, 3, null);
                                    f12 = fH;
                                    function8 = function7;
                                    j13 = jF;
                                    z9 = z6;
                                    eVar4 = eVar2;
                                    x1Var3 = x1VarH;
                                    function9 = function2A;
                                    j14 = jG;
                                    j15 = j12;
                                    i23 = i25;
                                } else {
                                    f11 = fK;
                                    o9Var3 = o9Var;
                                    f12 = fH;
                                    function8 = function7;
                                    j13 = jF;
                                    z9 = z6;
                                    eVar4 = eVar2;
                                    x1Var3 = x1VarH;
                                    function9 = function2A;
                                    j14 = jG;
                                    j15 = j12;
                                }
                            } else {
                                mVarA.n();
                                if ((i8 & 4) != 0) {
                                    i14 &= -897;
                                }
                                if ((i8 & 32) != 0) {
                                    i14 &= -458753;
                                }
                                if ((i8 & 64) != 0) {
                                    i14 &= -3670017;
                                }
                                if ((i8 & 128) != 0) {
                                    i14 &= -29360129;
                                }
                                if ((i8 & 512) != 0) {
                                    i14 &= -1879048193;
                                }
                                if ((i8 & 2048) != 0) {
                                    i23 &= -113;
                                }
                                j13 = j6;
                                j14 = j7;
                                f12 = f7;
                                j15 = j8;
                                function9 = function2;
                                function8 = function3;
                                o9Var3 = o9Var;
                                f11 = f8;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                            }
                            b0 b0Var = b0.DefaultSpatial;
                            h0VarB = s9.b(b0Var, mVarA, 6);
                            h0VarB2 = s9.b(b0Var, mVarA, 6);
                            h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                            i26 = (i14 & 896) ^ 384;
                            zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                            objN = mVarA.N();
                            if (zP || objN == p008n1.m.INSTANCE.a()) {
                                objN = new Function0() { // from class: i1.w8
                                    public final Object invoke() {
                                        return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            p008n1.Function0.i((Function0) objN, mVarA, 0);
                            objN2 = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN2 == companion.a()) {
                                objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                                mVarA.G(objN2);
                            }
                            p0Var = (p0) objN2;
                            boolean zP2 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                            i27 = i14 & 14;
                            if (i27 == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zP2 | z10;
                            objN3 = mVarA.N();
                            if (z11 || objN3 == companion.a()) {
                                objN3 = new Function0() { // from class: i1.x8
                                    public final Object invoke() {
                                        return C0306f9.D(gdVarT, p0Var, function0);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            Function0 function1 = (Function0) objN3;
                            boolean zP3 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                            if (i27 == 4) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            z13 = zP3 | z12;
                            objN4 = mVarA.N();
                            if (z13 || objN4 == companion.a()) {
                                objN4 = new Function1() { // from class: i1.y8
                                    public final Object invoke(Object obj) {
                                        return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            Function1 function10 = (Function1) objN4;
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                                mVarA.G(objN5);
                            }
                            bVar = (a0.b) objN5;
                            boolean zP4 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                            if (i27 == 4) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z14 | zP4;
                            objN6 = mVarA.N();
                            if (z15 || objN6 == companion.a()) {
                                objN6 = new Function0() { // from class: i1.z8
                                    public final Object invoke() {
                                        return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                    }
                                };
                                mVarA.G(objN6);
                            }
                            androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function1, gdVarT, o9Var3, bVar, p0Var, function10, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                            mVar2 = mVarA;
                            if (gdVarT.j()) {
                                mVar2.s(748459762);
                                z16 = (i26 <= 256 && mVar2.changed(gdVarT)) || (i14 & 384) == 256;
                                objN7 = mVar2.N();
                                if (z16 || objN7 == companion.a()) {
                                    objN7 = new f(gdVarT, null);
                                    mVar2.G(objN7);
                                }
                                p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                                mVar2.q();
                            } else {
                                mVar2.s(748521266);
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            gdVar2 = gdVarT;
                            j11 = j15;
                            o9Var2 = o9Var3;
                            eVar3 = eVar4;
                            f9 = f11;
                            z8 = z9;
                            x1Var2 = x1Var3;
                            j9 = j13;
                            j10 = j14;
                            f10 = f12;
                            function6 = function9;
                            function5 = function8;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            j9 = j6;
                            function5 = function3;
                            o9Var2 = o9Var;
                            f9 = f8;
                            z8 = z6;
                            eVar3 = eVar2;
                            gdVar2 = gdVarT;
                            x1Var2 = x1VarH;
                            j10 = j7;
                            f10 = f7;
                            j11 = j8;
                            function6 = function2;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.a9
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i23 |= 3072;
                    if ((i14 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i14 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i32 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                gdVarT = T(false, null, mVarA, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = l0.f13562a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = l0.f13562a.h(mVarA, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = l0.f13562a.f(mVarA, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = l0.f13562a.j(mVarA, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = j2.f13337a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12714a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                o9Var3 = new o9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                o9Var3 = o9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        } else {
                            if (i32 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                gdVarT = T(false, null, mVarA, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = l0.f13562a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = l0.f13562a.h(mVarA, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = l0.f13562a.f(mVarA, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = l0.f13562a.j(mVarA, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = j2.f13337a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12714a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                o9Var3 = new o9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                o9Var3 = o9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                        }
                        b0 b0Var2 = b0.DefaultSpatial;
                        h0VarB = s9.b(b0Var2, mVarA, 6);
                        h0VarB2 = s9.b(b0Var2, mVarA, 6);
                        h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                        i26 = (i14 & 896) ^ 384;
                        zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                        objN = mVarA.N();
                        if (zP) {
                            objN = new Function0() { // from class: i1.w8
                                public final Object invoke() {
                                    return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function0() { // from class: i1.w8
                                public final Object invoke() {
                                    return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            mVarA.G(objN);
                        }
                        p008n1.Function0.i((Function0) objN, mVarA, 0);
                        objN2 = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN2 == companion.a()) {
                            objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN2);
                        }
                        p0Var = (p0) objN2;
                        boolean zP5 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                        i27 = i14 & 14;
                        if (i27 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP5 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: i1.x8
                                public final Object invoke() {
                                    return C0306f9.D(gdVarT, p0Var, function0);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: i1.x8
                                public final Object invoke() {
                                    return C0306f9.D(gdVarT, p0Var, function0);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        Function0 function11 = (Function0) objN3;
                        boolean zP6 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                        if (i27 == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = zP6 | z12;
                        objN4 = mVarA.N();
                        if (z13) {
                            objN4 = new Function1() { // from class: i1.y8
                                public final Object invoke(Object obj) {
                                    return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.y8
                                public final Object invoke(Object obj) {
                                    return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        Function1 function12 = (Function1) objN4;
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                            mVarA.G(objN5);
                        }
                        bVar = (a0.b) objN5;
                        boolean zP7 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                        if (i27 == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | zP7;
                        objN6 = mVarA.N();
                        if (z15) {
                            objN6 = new Function0() { // from class: i1.z8
                                public final Object invoke() {
                                    return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                }
                            };
                            mVarA.G(objN6);
                        } else {
                            objN6 = new Function0() { // from class: i1.z8
                                public final Object invoke() {
                                    return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function11, gdVarT, o9Var3, bVar, p0Var, function12, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                        mVar2 = mVarA;
                        if (gdVarT.j()) {
                            mVar2.s(748459762);
                            if (i26 <= 256) {
                            }
                            objN7 = mVar2.N();
                            if (z16) {
                                objN7 = new f(gdVarT, null);
                                mVar2.G(objN7);
                            } else {
                                objN7 = new f(gdVarT, null);
                                mVar2.G(objN7);
                            }
                            p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                            mVar2.q();
                        } else {
                            mVar2.s(748521266);
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        gdVar2 = gdVarT;
                        j11 = j15;
                        o9Var2 = o9Var3;
                        eVar3 = eVar4;
                        f9 = f11;
                        z8 = z9;
                        x1Var2 = x1Var3;
                        j9 = j13;
                        j10 = j14;
                        f10 = f12;
                        function6 = function9;
                        function5 = function8;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        j9 = j6;
                        function5 = function3;
                        o9Var2 = o9Var;
                        f9 = f8;
                        z8 = z6;
                        eVar3 = eVar2;
                        gdVar2 = gdVarT;
                        x1Var2 = x1VarH;
                        j10 = j7;
                        f10 = f7;
                        j11 = j8;
                        function6 = function2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.a9
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                z6 = z5;
                if ((i6 & 196608) == 0) {
                    x1VarH = x1Var;
                    if ((i8 & 32) == 0) {
                        i31 = 65536;
                    } else {
                        i31 = 65536;
                    }
                    i9 |= i31;
                } else {
                    x1VarH = x1Var;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i30 = 524288;
                    } else {
                        i30 = 524288;
                    }
                    i9 |= i30;
                }
                if ((i6 & 12582912) == 0) {
                    int i35 = i9;
                    if ((i8 & 128) == 0) {
                        i29 = 4194304;
                    } else {
                        i29 = 4194304;
                    }
                    i14 = i35 | i29;
                } else {
                    i14 = i9;
                }
                i15 = i8 & 256;
                if (i15 != 0) {
                    i14 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i14 |= i16;
                }
                if ((i6 & 805306368) != 0) {
                    if ((i8 & 512) == 0) {
                        i28 = 268435456;
                    } else {
                        i28 = 268435456;
                    }
                    i14 |= i28;
                }
                i17 = i8 & 1024;
                if (i17 != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i7 & 48) != 0) {
                    i18 |= ((i8 & 2048) == 0 || !mVarA.P(function3)) ? 16 : 32;
                }
                i20 = i18;
                i21 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i21 != 0) {
                    i23 = i20 | 384;
                } else {
                    i22 = i20;
                    if ((i7 & 384) != 0) {
                        if (mVarA.changed(o9Var)) {
                            i24 = 256;
                        } else {
                            i24 = 128;
                        }
                        i22 |= i24;
                    }
                    i23 = i22;
                }
                if ((i8 & 8192) != 0) {
                    if ((i7 & 3072) == 0) {
                        i23 |= mVarA.P(function4) ? 2048 : 1024;
                    }
                    if ((i14 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i14 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i32 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                gdVarT = T(false, null, mVarA, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = l0.f13562a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = l0.f13562a.h(mVarA, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = l0.f13562a.f(mVarA, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = l0.f13562a.j(mVarA, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = j2.f13337a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12714a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                o9Var3 = new o9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                o9Var3 = o9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        } else {
                            if (i32 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                gdVarT = T(false, null, mVarA, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = l0.f13562a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = l0.f13562a.h(mVarA, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = l0.f13562a.f(mVarA, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = l0.f13562a.j(mVarA, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = j2.f13337a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12714a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                o9Var3 = new o9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                o9Var3 = o9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                        }
                        b0 b0Var3 = b0.DefaultSpatial;
                        h0VarB = s9.b(b0Var3, mVarA, 6);
                        h0VarB2 = s9.b(b0Var3, mVarA, 6);
                        h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                        i26 = (i14 & 896) ^ 384;
                        zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                        objN = mVarA.N();
                        if (zP) {
                            objN = new Function0() { // from class: i1.w8
                                public final Object invoke() {
                                    return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function0() { // from class: i1.w8
                                public final Object invoke() {
                                    return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            mVarA.G(objN);
                        }
                        p008n1.Function0.i((Function0) objN, mVarA, 0);
                        objN2 = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN2 == companion.a()) {
                            objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN2);
                        }
                        p0Var = (p0) objN2;
                        boolean zP8 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                        i27 = i14 & 14;
                        if (i27 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP8 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: i1.x8
                                public final Object invoke() {
                                    return C0306f9.D(gdVarT, p0Var, function0);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: i1.x8
                                public final Object invoke() {
                                    return C0306f9.D(gdVarT, p0Var, function0);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        Function0 function13 = (Function0) objN3;
                        boolean zP9 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                        if (i27 == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = zP9 | z12;
                        objN4 = mVarA.N();
                        if (z13) {
                            objN4 = new Function1() { // from class: i1.y8
                                public final Object invoke(Object obj) {
                                    return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.y8
                                public final Object invoke(Object obj) {
                                    return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        Function1 function14 = (Function1) objN4;
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                            mVarA.G(objN5);
                        }
                        bVar = (a0.b) objN5;
                        boolean zP10 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                        if (i27 == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | zP10;
                        objN6 = mVarA.N();
                        if (z15) {
                            objN6 = new Function0() { // from class: i1.z8
                                public final Object invoke() {
                                    return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                }
                            };
                            mVarA.G(objN6);
                        } else {
                            objN6 = new Function0() { // from class: i1.z8
                                public final Object invoke() {
                                    return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function13, gdVarT, o9Var3, bVar, p0Var, function14, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                        mVar2 = mVarA;
                        if (gdVarT.j()) {
                            mVar2.s(748459762);
                            if (i26 <= 256) {
                            }
                            objN7 = mVar2.N();
                            if (z16) {
                                objN7 = new f(gdVarT, null);
                                mVar2.G(objN7);
                            } else {
                                objN7 = new f(gdVarT, null);
                                mVar2.G(objN7);
                            }
                            p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                            mVar2.q();
                        } else {
                            mVar2.s(748521266);
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        gdVar2 = gdVarT;
                        j11 = j15;
                        o9Var2 = o9Var3;
                        eVar3 = eVar4;
                        f9 = f11;
                        z8 = z9;
                        x1Var2 = x1Var3;
                        j9 = j13;
                        j10 = j14;
                        f10 = f12;
                        function6 = function9;
                        function5 = function8;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        j9 = j6;
                        function5 = function3;
                        o9Var2 = o9Var;
                        f9 = f8;
                        z8 = z6;
                        eVar3 = eVar2;
                        gdVar2 = gdVarT;
                        x1Var2 = x1VarH;
                        j10 = j7;
                        f10 = f7;
                        j11 = j8;
                        function6 = function2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.a9
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i23 |= 3072;
                if ((i14 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i14 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    b0 b0Var4 = b0.DefaultSpatial;
                    h0VarB = s9.b(b0Var4, mVarA, 6);
                    h0VarB2 = s9.b(b0Var4, mVarA, 6);
                    h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                    i26 = (i14 & 896) ^ 384;
                    zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    }
                    p008n1.Function0.i((Function0) objN, mVarA, 0);
                    objN2 = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN2 == companion.a()) {
                        objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (p0) objN2;
                    boolean zP11 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP11 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function0 function15 = (Function0) objN3;
                    boolean zP12 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zP12 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function16 = (Function1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                        mVarA.G(objN5);
                    }
                    bVar = (a0.b) objN5;
                    boolean zP13 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                    if (i27 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | zP13;
                    objN6 = mVarA.N();
                    if (z15) {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    } else {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function15, gdVarT, o9Var3, bVar, p0Var, function16, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                    mVar2 = mVarA;
                    if (gdVarT.j()) {
                        mVar2.s(748459762);
                        if (i26 <= 256) {
                        }
                        objN7 = mVar2.N();
                        if (z16) {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        } else {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        }
                        p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                        mVar2.q();
                    } else {
                        mVar2.s(748521266);
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    gdVar2 = gdVarT;
                    j11 = j15;
                    o9Var2 = o9Var3;
                    eVar3 = eVar4;
                    f9 = f11;
                    z8 = z9;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    j9 = j6;
                    function5 = function3;
                    o9Var2 = o9Var;
                    f9 = f8;
                    z8 = z6;
                    eVar3 = eVar2;
                    gdVar2 = gdVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.a9
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            f8 = f6;
            i12 = i8 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i9 |= i13;
                }
                if ((i6 & 196608) == 0) {
                    x1VarH = x1Var;
                    if ((i8 & 32) == 0) {
                        i31 = 65536;
                    } else {
                        i31 = 65536;
                    }
                    i9 |= i31;
                } else {
                    x1VarH = x1Var;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i30 = 524288;
                    } else {
                        i30 = 524288;
                    }
                    i9 |= i30;
                }
                if ((i6 & 12582912) == 0) {
                    int i36 = i9;
                    if ((i8 & 128) == 0) {
                        i29 = 4194304;
                    } else {
                        i29 = 4194304;
                    }
                    i14 = i36 | i29;
                } else {
                    i14 = i9;
                }
                i15 = i8 & 256;
                if (i15 != 0) {
                    i14 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i14 |= i16;
                }
                if ((i6 & 805306368) != 0) {
                    if ((i8 & 512) == 0) {
                        i28 = 268435456;
                    } else {
                        i28 = 268435456;
                    }
                    i14 |= i28;
                }
                i17 = i8 & 1024;
                if (i17 != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i7 & 48) != 0) {
                    i18 |= ((i8 & 2048) == 0 || !mVarA.P(function3)) ? 16 : 32;
                }
                i20 = i18;
                i21 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i21 != 0) {
                    i23 = i20 | 384;
                } else {
                    i22 = i20;
                    if ((i7 & 384) != 0) {
                        if (mVarA.changed(o9Var)) {
                            i24 = 256;
                        } else {
                            i24 = 128;
                        }
                        i22 |= i24;
                    }
                    i23 = i22;
                }
                if ((i8 & 8192) != 0) {
                    if ((i7 & 3072) == 0) {
                        i23 |= mVarA.P(function4) ? 2048 : 1024;
                    }
                    if ((i14 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i14 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i32 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                gdVarT = T(false, null, mVarA, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = l0.f13562a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = l0.f13562a.h(mVarA, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = l0.f13562a.f(mVarA, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = l0.f13562a.j(mVarA, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = j2.f13337a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12714a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                o9Var3 = new o9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                o9Var3 = o9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        } else {
                            if (i32 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                gdVarT = T(false, null, mVarA, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = l0.f13562a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = l0.f13562a.h(mVarA, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = l0.f13562a.f(mVarA, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = l0.f13562a.j(mVarA, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = j2.f13337a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12714a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                o9Var3 = new o9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                o9Var3 = o9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                        }
                        b0 b0Var5 = b0.DefaultSpatial;
                        h0VarB = s9.b(b0Var5, mVarA, 6);
                        h0VarB2 = s9.b(b0Var5, mVarA, 6);
                        h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                        i26 = (i14 & 896) ^ 384;
                        zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                        objN = mVarA.N();
                        if (zP) {
                            objN = new Function0() { // from class: i1.w8
                                public final Object invoke() {
                                    return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function0() { // from class: i1.w8
                                public final Object invoke() {
                                    return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            mVarA.G(objN);
                        }
                        p008n1.Function0.i((Function0) objN, mVarA, 0);
                        objN2 = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN2 == companion.a()) {
                            objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN2);
                        }
                        p0Var = (p0) objN2;
                        boolean zP14 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                        i27 = i14 & 14;
                        if (i27 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP14 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: i1.x8
                                public final Object invoke() {
                                    return C0306f9.D(gdVarT, p0Var, function0);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: i1.x8
                                public final Object invoke() {
                                    return C0306f9.D(gdVarT, p0Var, function0);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        Function0 function17 = (Function0) objN3;
                        boolean zP15 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                        if (i27 == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = zP15 | z12;
                        objN4 = mVarA.N();
                        if (z13) {
                            objN4 = new Function1() { // from class: i1.y8
                                public final Object invoke(Object obj) {
                                    return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.y8
                                public final Object invoke(Object obj) {
                                    return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        Function1 function18 = (Function1) objN4;
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                            mVarA.G(objN5);
                        }
                        bVar = (a0.b) objN5;
                        boolean zP16 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                        if (i27 == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | zP16;
                        objN6 = mVarA.N();
                        if (z15) {
                            objN6 = new Function0() { // from class: i1.z8
                                public final Object invoke() {
                                    return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                }
                            };
                            mVarA.G(objN6);
                        } else {
                            objN6 = new Function0() { // from class: i1.z8
                                public final Object invoke() {
                                    return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function17, gdVarT, o9Var3, bVar, p0Var, function18, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                        mVar2 = mVarA;
                        if (gdVarT.j()) {
                            mVar2.s(748459762);
                            if (i26 <= 256) {
                            }
                            objN7 = mVar2.N();
                            if (z16) {
                                objN7 = new f(gdVarT, null);
                                mVar2.G(objN7);
                            } else {
                                objN7 = new f(gdVarT, null);
                                mVar2.G(objN7);
                            }
                            p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                            mVar2.q();
                        } else {
                            mVar2.s(748521266);
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        gdVar2 = gdVarT;
                        j11 = j15;
                        o9Var2 = o9Var3;
                        eVar3 = eVar4;
                        f9 = f11;
                        z8 = z9;
                        x1Var2 = x1Var3;
                        j9 = j13;
                        j10 = j14;
                        f10 = f12;
                        function6 = function9;
                        function5 = function8;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        j9 = j6;
                        function5 = function3;
                        o9Var2 = o9Var;
                        f9 = f8;
                        z8 = z6;
                        eVar3 = eVar2;
                        gdVar2 = gdVarT;
                        x1Var2 = x1VarH;
                        j10 = j7;
                        f10 = f7;
                        j11 = j8;
                        function6 = function2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.a9
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i23 |= 3072;
                if ((i14 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i14 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    b0 b0Var6 = b0.DefaultSpatial;
                    h0VarB = s9.b(b0Var6, mVarA, 6);
                    h0VarB2 = s9.b(b0Var6, mVarA, 6);
                    h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                    i26 = (i14 & 896) ^ 384;
                    zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    }
                    p008n1.Function0.i((Function0) objN, mVarA, 0);
                    objN2 = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN2 == companion.a()) {
                        objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (p0) objN2;
                    boolean zP17 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP17 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function0 function19 = (Function0) objN3;
                    boolean zP18 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zP18 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function110 = (Function1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                        mVarA.G(objN5);
                    }
                    bVar = (a0.b) objN5;
                    boolean zP19 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                    if (i27 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | zP19;
                    objN6 = mVarA.N();
                    if (z15) {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    } else {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function19, gdVarT, o9Var3, bVar, p0Var, function110, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                    mVar2 = mVarA;
                    if (gdVarT.j()) {
                        mVar2.s(748459762);
                        if (i26 <= 256) {
                        }
                        objN7 = mVar2.N();
                        if (z16) {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        } else {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        }
                        p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                        mVar2.q();
                    } else {
                        mVar2.s(748521266);
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    gdVar2 = gdVarT;
                    j11 = j15;
                    o9Var2 = o9Var3;
                    eVar3 = eVar4;
                    f9 = f11;
                    z8 = z9;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    j9 = j6;
                    function5 = function3;
                    o9Var2 = o9Var;
                    f9 = f8;
                    z8 = z6;
                    eVar3 = eVar2;
                    gdVar2 = gdVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.a9
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z6 = z5;
            if ((i6 & 196608) == 0) {
                x1VarH = x1Var;
                if ((i8 & 32) == 0) {
                    i31 = 65536;
                } else {
                    i31 = 65536;
                }
                i9 |= i31;
            } else {
                x1VarH = x1Var;
            }
            if ((i6 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i30 = 524288;
                } else {
                    i30 = 524288;
                }
                i9 |= i30;
            }
            if ((i6 & 12582912) == 0) {
                int i37 = i9;
                if ((i8 & 128) == 0) {
                    i29 = 4194304;
                } else {
                    i29 = 4194304;
                }
                i14 = i37 | i29;
            } else {
                i14 = i9;
            }
            i15 = i8 & 256;
            if (i15 != 0) {
                i14 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.u(f7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i14 |= i16;
            }
            if ((i6 & 805306368) != 0) {
                if ((i8 & 512) == 0) {
                    i28 = 268435456;
                } else {
                    i28 = 268435456;
                }
                i14 |= i28;
            }
            i17 = i8 & 1024;
            if (i17 != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function2)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i7 & 48) != 0) {
                i18 |= ((i8 & 2048) == 0 || !mVarA.P(function3)) ? 16 : 32;
            }
            i20 = i18;
            i21 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i21 != 0) {
                i23 = i20 | 384;
            } else {
                i22 = i20;
                if ((i7 & 384) != 0) {
                    if (mVarA.changed(o9Var)) {
                        i24 = 256;
                    } else {
                        i24 = 128;
                    }
                    i22 |= i24;
                }
                i23 = i22;
            }
            if ((i8 & 8192) != 0) {
                if ((i7 & 3072) == 0) {
                    i23 |= mVarA.P(function4) ? 2048 : 1024;
                }
                if ((i14 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i14 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    b0 b0Var7 = b0.DefaultSpatial;
                    h0VarB = s9.b(b0Var7, mVarA, 6);
                    h0VarB2 = s9.b(b0Var7, mVarA, 6);
                    h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                    i26 = (i14 & 896) ^ 384;
                    zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    }
                    p008n1.Function0.i((Function0) objN, mVarA, 0);
                    objN2 = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN2 == companion.a()) {
                        objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (p0) objN2;
                    boolean zP110 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP110 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function0 function111 = (Function0) objN3;
                    boolean zP111 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zP111 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function112 = (Function1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                        mVarA.G(objN5);
                    }
                    bVar = (a0.b) objN5;
                    boolean zP112 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                    if (i27 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | zP112;
                    objN6 = mVarA.N();
                    if (z15) {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    } else {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function111, gdVarT, o9Var3, bVar, p0Var, function112, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                    mVar2 = mVarA;
                    if (gdVarT.j()) {
                        mVar2.s(748459762);
                        if (i26 <= 256) {
                        }
                        objN7 = mVar2.N();
                        if (z16) {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        } else {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        }
                        p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                        mVar2.q();
                    } else {
                        mVar2.s(748521266);
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    gdVar2 = gdVarT;
                    j11 = j15;
                    o9Var2 = o9Var3;
                    eVar3 = eVar4;
                    f9 = f11;
                    z8 = z9;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    j9 = j6;
                    function5 = function3;
                    o9Var2 = o9Var;
                    f9 = f8;
                    z8 = z6;
                    eVar3 = eVar2;
                    gdVar2 = gdVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.a9
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i23 |= 3072;
            if ((i14 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i14 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i32 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        gdVarT = T(false, null, mVarA, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = l0.f13562a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = l0.f13562a.h(mVarA, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = l0.f13562a.f(mVarA, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = l0.f13562a.j(mVarA, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = j2.f13337a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12714a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        o9Var3 = new o9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        o9Var3 = o9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                } else {
                    if (i32 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        gdVarT = T(false, null, mVarA, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = l0.f13562a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = l0.f13562a.h(mVarA, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = l0.f13562a.f(mVarA, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = l0.f13562a.j(mVarA, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = j2.f13337a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12714a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        o9Var3 = new o9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        o9Var3 = o9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                }
                b0 b0Var8 = b0.DefaultSpatial;
                h0VarB = s9.b(b0Var8, mVarA, 6);
                h0VarB2 = s9.b(b0Var8, mVarA, 6);
                h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                i26 = (i14 & 896) ^ 384;
                zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                objN = mVarA.N();
                if (zP) {
                    objN = new Function0() { // from class: i1.w8
                        public final Object invoke() {
                            return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function0() { // from class: i1.w8
                        public final Object invoke() {
                            return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    mVarA.G(objN);
                }
                p008n1.Function0.i((Function0) objN, mVarA, 0);
                objN2 = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN2 == companion.a()) {
                    objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN2);
                }
                p0Var = (p0) objN2;
                boolean zP113 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                i27 = i14 & 14;
                if (i27 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP113 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: i1.x8
                        public final Object invoke() {
                            return C0306f9.D(gdVarT, p0Var, function0);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: i1.x8
                        public final Object invoke() {
                            return C0306f9.D(gdVarT, p0Var, function0);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function0 function113 = (Function0) objN3;
                boolean zP114 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                if (i27 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zP114 | z12;
                objN4 = mVarA.N();
                if (z13) {
                    objN4 = new Function1() { // from class: i1.y8
                        public final Object invoke(Object obj) {
                            return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.y8
                        public final Object invoke(Object obj) {
                            return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                }
                Function1 function114 = (Function1) objN4;
                objN5 = mVarA.N();
                if (objN5 == companion.a()) {
                    objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                    mVarA.G(objN5);
                }
                bVar = (a0.b) objN5;
                boolean zP115 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                if (i27 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | zP115;
                objN6 = mVarA.N();
                if (z15) {
                    objN6 = new Function0() { // from class: i1.z8
                        public final Object invoke() {
                            return C0306f9.A(gdVarT, p0Var, bVar, function0);
                        }
                    };
                    mVarA.G(objN6);
                } else {
                    objN6 = new Function0() { // from class: i1.z8
                        public final Object invoke() {
                            return C0306f9.A(gdVarT, p0Var, bVar, function0);
                        }
                    };
                    mVarA.G(objN6);
                }
                androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function113, gdVarT, o9Var3, bVar, p0Var, function114, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                mVar2 = mVarA;
                if (gdVarT.j()) {
                    mVar2.s(748459762);
                    if (i26 <= 256) {
                    }
                    objN7 = mVar2.N();
                    if (z16) {
                        objN7 = new f(gdVarT, null);
                        mVar2.G(objN7);
                    } else {
                        objN7 = new f(gdVarT, null);
                        mVar2.G(objN7);
                    }
                    p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                    mVar2.q();
                } else {
                    mVar2.s(748521266);
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                gdVar2 = gdVarT;
                j11 = j15;
                o9Var2 = o9Var3;
                eVar3 = eVar4;
                f9 = f11;
                z8 = z9;
                x1Var2 = x1Var3;
                j9 = j13;
                j10 = j14;
                f10 = f12;
                function6 = function9;
                function5 = function8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                j9 = j6;
                function5 = function3;
                o9Var2 = o9Var;
                f9 = f8;
                z8 = z6;
                eVar3 = eVar2;
                gdVar2 = gdVarT;
                x1Var2 = x1VarH;
                j10 = j7;
                f10 = f7;
                j11 = j8;
                function6 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.a9
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        eVar2 = eVar;
        if ((i6 & 384) == 0) {
            if ((i8 & 4) == 0) {
                gdVarT = gdVar;
                if (mVarA.changed(gdVarT)) {
                }
                i9 |= i33;
            } else {
                gdVarT = gdVar;
            }
            i9 |= i33;
        } else {
            gdVarT = gdVar;
        }
        i10 = i8 & 8;
        if (i10 != 0) {
            if ((i6 & 3072) == 0) {
                f8 = f6;
                if (mVarA.u(f8)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i9 |= i11;
            }
            i12 = i8 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i9 |= i13;
                }
                if ((i6 & 196608) == 0) {
                    x1VarH = x1Var;
                    if ((i8 & 32) == 0) {
                        i31 = 65536;
                    } else {
                        i31 = 65536;
                    }
                    i9 |= i31;
                } else {
                    x1VarH = x1Var;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i30 = 524288;
                    } else {
                        i30 = 524288;
                    }
                    i9 |= i30;
                }
                if ((i6 & 12582912) == 0) {
                    int i38 = i9;
                    if ((i8 & 128) == 0) {
                        i29 = 4194304;
                    } else {
                        i29 = 4194304;
                    }
                    i14 = i38 | i29;
                } else {
                    i14 = i9;
                }
                i15 = i8 & 256;
                if (i15 != 0) {
                    i14 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i14 |= i16;
                }
                if ((i6 & 805306368) != 0) {
                    if ((i8 & 512) == 0) {
                        i28 = 268435456;
                    } else {
                        i28 = 268435456;
                    }
                    i14 |= i28;
                }
                i17 = i8 & 1024;
                if (i17 != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i7 & 48) != 0) {
                    i18 |= ((i8 & 2048) == 0 || !mVarA.P(function3)) ? 16 : 32;
                }
                i20 = i18;
                i21 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i21 != 0) {
                    i23 = i20 | 384;
                } else {
                    i22 = i20;
                    if ((i7 & 384) != 0) {
                        if (mVarA.changed(o9Var)) {
                            i24 = 256;
                        } else {
                            i24 = 128;
                        }
                        i22 |= i24;
                    }
                    i23 = i22;
                }
                if ((i8 & 8192) != 0) {
                    if ((i7 & 3072) == 0) {
                        i23 |= mVarA.P(function4) ? 2048 : 1024;
                    }
                    if ((i14 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i14 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i32 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                gdVarT = T(false, null, mVarA, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = l0.f13562a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = l0.f13562a.h(mVarA, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = l0.f13562a.f(mVarA, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = l0.f13562a.j(mVarA, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = j2.f13337a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12714a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                o9Var3 = new o9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                o9Var3 = o9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        } else {
                            if (i32 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                gdVarT = T(false, null, mVarA, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = l0.f13562a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = l0.f13562a.h(mVarA, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = l0.f13562a.f(mVarA, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = x3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = l0.f13562a.j(mVarA, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = j2.f13337a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12714a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                o9Var3 = new o9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                o9Var3 = o9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z9 = z6;
                                eVar4 = eVar2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                        }
                        b0 b0Var9 = b0.DefaultSpatial;
                        h0VarB = s9.b(b0Var9, mVarA, 6);
                        h0VarB2 = s9.b(b0Var9, mVarA, 6);
                        h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                        i26 = (i14 & 896) ^ 384;
                        zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                        objN = mVarA.N();
                        if (zP) {
                            objN = new Function0() { // from class: i1.w8
                                public final Object invoke() {
                                    return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function0() { // from class: i1.w8
                                public final Object invoke() {
                                    return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            mVarA.G(objN);
                        }
                        p008n1.Function0.i((Function0) objN, mVarA, 0);
                        objN2 = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN2 == companion.a()) {
                            objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN2);
                        }
                        p0Var = (p0) objN2;
                        boolean zP116 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                        i27 = i14 & 14;
                        if (i27 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zP116 | z10;
                        objN3 = mVarA.N();
                        if (z11) {
                            objN3 = new Function0() { // from class: i1.x8
                                public final Object invoke() {
                                    return C0306f9.D(gdVarT, p0Var, function0);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: i1.x8
                                public final Object invoke() {
                                    return C0306f9.D(gdVarT, p0Var, function0);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        Function0 function115 = (Function0) objN3;
                        boolean zP117 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                        if (i27 == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = zP117 | z12;
                        objN4 = mVarA.N();
                        if (z13) {
                            objN4 = new Function1() { // from class: i1.y8
                                public final Object invoke(Object obj) {
                                    return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.y8
                                public final Object invoke(Object obj) {
                                    return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        Function1 function116 = (Function1) objN4;
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                            mVarA.G(objN5);
                        }
                        bVar = (a0.b) objN5;
                        boolean zP118 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                        if (i27 == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | zP118;
                        objN6 = mVarA.N();
                        if (z15) {
                            objN6 = new Function0() { // from class: i1.z8
                                public final Object invoke() {
                                    return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                }
                            };
                            mVarA.G(objN6);
                        } else {
                            objN6 = new Function0() { // from class: i1.z8
                                public final Object invoke() {
                                    return C0306f9.A(gdVarT, p0Var, bVar, function0);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function115, gdVarT, o9Var3, bVar, p0Var, function116, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                        mVar2 = mVarA;
                        if (gdVarT.j()) {
                            mVar2.s(748459762);
                            if (i26 <= 256) {
                            }
                            objN7 = mVar2.N();
                            if (z16) {
                                objN7 = new f(gdVarT, null);
                                mVar2.G(objN7);
                            } else {
                                objN7 = new f(gdVarT, null);
                                mVar2.G(objN7);
                            }
                            p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                            mVar2.q();
                        } else {
                            mVar2.s(748521266);
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        gdVar2 = gdVarT;
                        j11 = j15;
                        o9Var2 = o9Var3;
                        eVar3 = eVar4;
                        f9 = f11;
                        z8 = z9;
                        x1Var2 = x1Var3;
                        j9 = j13;
                        j10 = j14;
                        f10 = f12;
                        function6 = function9;
                        function5 = function8;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        j9 = j6;
                        function5 = function3;
                        o9Var2 = o9Var;
                        f9 = f8;
                        z8 = z6;
                        eVar3 = eVar2;
                        gdVar2 = gdVarT;
                        x1Var2 = x1VarH;
                        j10 = j7;
                        f10 = f7;
                        j11 = j8;
                        function6 = function2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.a9
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i23 |= 3072;
                if ((i14 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i14 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    b0 b0Var10 = b0.DefaultSpatial;
                    h0VarB = s9.b(b0Var10, mVarA, 6);
                    h0VarB2 = s9.b(b0Var10, mVarA, 6);
                    h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                    i26 = (i14 & 896) ^ 384;
                    zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    }
                    p008n1.Function0.i((Function0) objN, mVarA, 0);
                    objN2 = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN2 == companion.a()) {
                        objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (p0) objN2;
                    boolean zP119 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP119 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function0 function117 = (Function0) objN3;
                    boolean zP1110 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zP1110 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function118 = (Function1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                        mVarA.G(objN5);
                    }
                    bVar = (a0.b) objN5;
                    boolean zP1111 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                    if (i27 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | zP1111;
                    objN6 = mVarA.N();
                    if (z15) {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    } else {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function117, gdVarT, o9Var3, bVar, p0Var, function118, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                    mVar2 = mVarA;
                    if (gdVarT.j()) {
                        mVar2.s(748459762);
                        if (i26 <= 256) {
                        }
                        objN7 = mVar2.N();
                        if (z16) {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        } else {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        }
                        p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                        mVar2.q();
                    } else {
                        mVar2.s(748521266);
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    gdVar2 = gdVarT;
                    j11 = j15;
                    o9Var2 = o9Var3;
                    eVar3 = eVar4;
                    f9 = f11;
                    z8 = z9;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    j9 = j6;
                    function5 = function3;
                    o9Var2 = o9Var;
                    f9 = f8;
                    z8 = z6;
                    eVar3 = eVar2;
                    gdVar2 = gdVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.a9
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z6 = z5;
            if ((i6 & 196608) == 0) {
                x1VarH = x1Var;
                if ((i8 & 32) == 0) {
                    i31 = 65536;
                } else {
                    i31 = 65536;
                }
                i9 |= i31;
            } else {
                x1VarH = x1Var;
            }
            if ((i6 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i30 = 524288;
                } else {
                    i30 = 524288;
                }
                i9 |= i30;
            }
            if ((i6 & 12582912) == 0) {
                int i39 = i9;
                if ((i8 & 128) == 0) {
                    i29 = 4194304;
                } else {
                    i29 = 4194304;
                }
                i14 = i39 | i29;
            } else {
                i14 = i9;
            }
            i15 = i8 & 256;
            if (i15 != 0) {
                i14 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.u(f7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i14 |= i16;
            }
            if ((i6 & 805306368) != 0) {
                if ((i8 & 512) == 0) {
                    i28 = 268435456;
                } else {
                    i28 = 268435456;
                }
                i14 |= i28;
            }
            i17 = i8 & 1024;
            if (i17 != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function2)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i7 & 48) != 0) {
                i18 |= ((i8 & 2048) == 0 || !mVarA.P(function3)) ? 16 : 32;
            }
            i20 = i18;
            i21 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i21 != 0) {
                i23 = i20 | 384;
            } else {
                i22 = i20;
                if ((i7 & 384) != 0) {
                    if (mVarA.changed(o9Var)) {
                        i24 = 256;
                    } else {
                        i24 = 128;
                    }
                    i22 |= i24;
                }
                i23 = i22;
            }
            if ((i8 & 8192) != 0) {
                if ((i7 & 3072) == 0) {
                    i23 |= mVarA.P(function4) ? 2048 : 1024;
                }
                if ((i14 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i14 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    b0 b0Var11 = b0.DefaultSpatial;
                    h0VarB = s9.b(b0Var11, mVarA, 6);
                    h0VarB2 = s9.b(b0Var11, mVarA, 6);
                    h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                    i26 = (i14 & 896) ^ 384;
                    zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    }
                    p008n1.Function0.i((Function0) objN, mVarA, 0);
                    objN2 = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN2 == companion.a()) {
                        objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (p0) objN2;
                    boolean zP1112 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP1112 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function0 function119 = (Function0) objN3;
                    boolean zP1113 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zP1113 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function1110 = (Function1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                        mVarA.G(objN5);
                    }
                    bVar = (a0.b) objN5;
                    boolean zP1114 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                    if (i27 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | zP1114;
                    objN6 = mVarA.N();
                    if (z15) {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    } else {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function119, gdVarT, o9Var3, bVar, p0Var, function1110, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                    mVar2 = mVarA;
                    if (gdVarT.j()) {
                        mVar2.s(748459762);
                        if (i26 <= 256) {
                        }
                        objN7 = mVar2.N();
                        if (z16) {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        } else {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        }
                        p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                        mVar2.q();
                    } else {
                        mVar2.s(748521266);
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    gdVar2 = gdVarT;
                    j11 = j15;
                    o9Var2 = o9Var3;
                    eVar3 = eVar4;
                    f9 = f11;
                    z8 = z9;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    j9 = j6;
                    function5 = function3;
                    o9Var2 = o9Var;
                    f9 = f8;
                    z8 = z6;
                    eVar3 = eVar2;
                    gdVar2 = gdVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.a9
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i23 |= 3072;
            if ((i14 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i14 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i32 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        gdVarT = T(false, null, mVarA, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = l0.f13562a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = l0.f13562a.h(mVarA, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = l0.f13562a.f(mVarA, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = l0.f13562a.j(mVarA, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = j2.f13337a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12714a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        o9Var3 = new o9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        o9Var3 = o9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                } else {
                    if (i32 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        gdVarT = T(false, null, mVarA, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = l0.f13562a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = l0.f13562a.h(mVarA, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = l0.f13562a.f(mVarA, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = l0.f13562a.j(mVarA, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = j2.f13337a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12714a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        o9Var3 = new o9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        o9Var3 = o9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                }
                b0 b0Var12 = b0.DefaultSpatial;
                h0VarB = s9.b(b0Var12, mVarA, 6);
                h0VarB2 = s9.b(b0Var12, mVarA, 6);
                h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                i26 = (i14 & 896) ^ 384;
                zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                objN = mVarA.N();
                if (zP) {
                    objN = new Function0() { // from class: i1.w8
                        public final Object invoke() {
                            return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function0() { // from class: i1.w8
                        public final Object invoke() {
                            return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    mVarA.G(objN);
                }
                p008n1.Function0.i((Function0) objN, mVarA, 0);
                objN2 = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN2 == companion.a()) {
                    objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN2);
                }
                p0Var = (p0) objN2;
                boolean zP1115 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                i27 = i14 & 14;
                if (i27 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP1115 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: i1.x8
                        public final Object invoke() {
                            return C0306f9.D(gdVarT, p0Var, function0);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: i1.x8
                        public final Object invoke() {
                            return C0306f9.D(gdVarT, p0Var, function0);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function0 function1111 = (Function0) objN3;
                boolean zP1116 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                if (i27 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zP1116 | z12;
                objN4 = mVarA.N();
                if (z13) {
                    objN4 = new Function1() { // from class: i1.y8
                        public final Object invoke(Object obj) {
                            return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.y8
                        public final Object invoke(Object obj) {
                            return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                }
                Function1 function1112 = (Function1) objN4;
                objN5 = mVarA.N();
                if (objN5 == companion.a()) {
                    objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                    mVarA.G(objN5);
                }
                bVar = (a0.b) objN5;
                boolean zP1117 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                if (i27 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | zP1117;
                objN6 = mVarA.N();
                if (z15) {
                    objN6 = new Function0() { // from class: i1.z8
                        public final Object invoke() {
                            return C0306f9.A(gdVarT, p0Var, bVar, function0);
                        }
                    };
                    mVarA.G(objN6);
                } else {
                    objN6 = new Function0() { // from class: i1.z8
                        public final Object invoke() {
                            return C0306f9.A(gdVarT, p0Var, bVar, function0);
                        }
                    };
                    mVarA.G(objN6);
                }
                androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function1111, gdVarT, o9Var3, bVar, p0Var, function1112, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                mVar2 = mVarA;
                if (gdVarT.j()) {
                    mVar2.s(748459762);
                    if (i26 <= 256) {
                    }
                    objN7 = mVar2.N();
                    if (z16) {
                        objN7 = new f(gdVarT, null);
                        mVar2.G(objN7);
                    } else {
                        objN7 = new f(gdVarT, null);
                        mVar2.G(objN7);
                    }
                    p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                    mVar2.q();
                } else {
                    mVar2.s(748521266);
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                gdVar2 = gdVarT;
                j11 = j15;
                o9Var2 = o9Var3;
                eVar3 = eVar4;
                f9 = f11;
                z8 = z9;
                x1Var2 = x1Var3;
                j9 = j13;
                j10 = j14;
                f10 = f12;
                function6 = function9;
                function5 = function8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                j9 = j6;
                function5 = function3;
                o9Var2 = o9Var;
                f9 = f8;
                z8 = z6;
                eVar3 = eVar2;
                gdVar2 = gdVarT;
                x1Var2 = x1VarH;
                j10 = j7;
                f10 = f7;
                j11 = j8;
                function6 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.a9
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        f8 = f6;
        i12 = i8 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i9 |= i13;
            }
            if ((i6 & 196608) == 0) {
                x1VarH = x1Var;
                if ((i8 & 32) == 0) {
                    i31 = 65536;
                } else {
                    i31 = 65536;
                }
                i9 |= i31;
            } else {
                x1VarH = x1Var;
            }
            if ((i6 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i30 = 524288;
                } else {
                    i30 = 524288;
                }
                i9 |= i30;
            }
            if ((i6 & 12582912) == 0) {
                int i310 = i9;
                if ((i8 & 128) == 0) {
                    i29 = 4194304;
                } else {
                    i29 = 4194304;
                }
                i14 = i310 | i29;
            } else {
                i14 = i9;
            }
            i15 = i8 & 256;
            if (i15 != 0) {
                i14 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.u(f7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i14 |= i16;
            }
            if ((i6 & 805306368) != 0) {
                if ((i8 & 512) == 0) {
                    i28 = 268435456;
                } else {
                    i28 = 268435456;
                }
                i14 |= i28;
            }
            i17 = i8 & 1024;
            if (i17 != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function2)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i7 & 48) != 0) {
                i18 |= ((i8 & 2048) == 0 || !mVarA.P(function3)) ? 16 : 32;
            }
            i20 = i18;
            i21 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i21 != 0) {
                i23 = i20 | 384;
            } else {
                i22 = i20;
                if ((i7 & 384) != 0) {
                    if (mVarA.changed(o9Var)) {
                        i24 = 256;
                    } else {
                        i24 = 128;
                    }
                    i22 |= i24;
                }
                i23 = i22;
            }
            if ((i8 & 8192) != 0) {
                if ((i7 & 3072) == 0) {
                    i23 |= mVarA.P(function4) ? 2048 : 1024;
                }
                if ((i14 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i14 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            gdVarT = T(false, null, mVarA, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = l0.f13562a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = l0.f13562a.h(mVarA, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = l0.f13562a.f(mVarA, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = x3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = l0.f13562a.j(mVarA, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = j2.f13337a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12714a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            o9Var3 = new o9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            o9Var3 = o9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z9 = z6;
                            eVar4 = eVar2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    b0 b0Var13 = b0.DefaultSpatial;
                    h0VarB = s9.b(b0Var13, mVarA, 6);
                    h0VarB2 = s9.b(b0Var13, mVarA, 6);
                    h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                    i26 = (i14 & 896) ^ 384;
                    zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                    objN = mVarA.N();
                    if (zP) {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function0() { // from class: i1.w8
                            public final Object invoke() {
                                return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        mVarA.G(objN);
                    }
                    p008n1.Function0.i((Function0) objN, mVarA, 0);
                    objN2 = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN2 == companion.a()) {
                        objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (p0) objN2;
                    boolean zP1118 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zP1118 | z10;
                    objN3 = mVarA.N();
                    if (z11) {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: i1.x8
                            public final Object invoke() {
                                return C0306f9.D(gdVarT, p0Var, function0);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function0 function1113 = (Function0) objN3;
                    boolean zP1119 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zP1119 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.y8
                            public final Object invoke(Object obj) {
                                return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function1114 = (Function1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                        mVarA.G(objN5);
                    }
                    bVar = (a0.b) objN5;
                    boolean zP11110 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                    if (i27 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | zP11110;
                    objN6 = mVarA.N();
                    if (z15) {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    } else {
                        objN6 = new Function0() { // from class: i1.z8
                            public final Object invoke() {
                                return C0306f9.A(gdVarT, p0Var, bVar, function0);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function1113, gdVarT, o9Var3, bVar, p0Var, function1114, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                    mVar2 = mVarA;
                    if (gdVarT.j()) {
                        mVar2.s(748459762);
                        if (i26 <= 256) {
                        }
                        objN7 = mVar2.N();
                        if (z16) {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        } else {
                            objN7 = new f(gdVarT, null);
                            mVar2.G(objN7);
                        }
                        p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                        mVar2.q();
                    } else {
                        mVar2.s(748521266);
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    gdVar2 = gdVarT;
                    j11 = j15;
                    o9Var2 = o9Var3;
                    eVar3 = eVar4;
                    f9 = f11;
                    z8 = z9;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    j9 = j6;
                    function5 = function3;
                    o9Var2 = o9Var;
                    f9 = f8;
                    z8 = z6;
                    eVar3 = eVar2;
                    gdVar2 = gdVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.a9
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i23 |= 3072;
            if ((i14 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i14 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i32 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        gdVarT = T(false, null, mVarA, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = l0.f13562a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = l0.f13562a.h(mVarA, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = l0.f13562a.f(mVarA, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = l0.f13562a.j(mVarA, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = j2.f13337a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12714a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        o9Var3 = new o9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        o9Var3 = o9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                } else {
                    if (i32 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        gdVarT = T(false, null, mVarA, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = l0.f13562a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = l0.f13562a.h(mVarA, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = l0.f13562a.f(mVarA, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = l0.f13562a.j(mVarA, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = j2.f13337a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12714a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        o9Var3 = new o9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        o9Var3 = o9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                }
                b0 b0Var14 = b0.DefaultSpatial;
                h0VarB = s9.b(b0Var14, mVarA, 6);
                h0VarB2 = s9.b(b0Var14, mVarA, 6);
                h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                i26 = (i14 & 896) ^ 384;
                zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                objN = mVarA.N();
                if (zP) {
                    objN = new Function0() { // from class: i1.w8
                        public final Object invoke() {
                            return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function0() { // from class: i1.w8
                        public final Object invoke() {
                            return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    mVarA.G(objN);
                }
                p008n1.Function0.i((Function0) objN, mVarA, 0);
                objN2 = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN2 == companion.a()) {
                    objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN2);
                }
                p0Var = (p0) objN2;
                boolean zP11111 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                i27 = i14 & 14;
                if (i27 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP11111 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: i1.x8
                        public final Object invoke() {
                            return C0306f9.D(gdVarT, p0Var, function0);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: i1.x8
                        public final Object invoke() {
                            return C0306f9.D(gdVarT, p0Var, function0);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function0 function1115 = (Function0) objN3;
                boolean zP11112 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                if (i27 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zP11112 | z12;
                objN4 = mVarA.N();
                if (z13) {
                    objN4 = new Function1() { // from class: i1.y8
                        public final Object invoke(Object obj) {
                            return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.y8
                        public final Object invoke(Object obj) {
                            return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                }
                Function1 function1116 = (Function1) objN4;
                objN5 = mVarA.N();
                if (objN5 == companion.a()) {
                    objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                    mVarA.G(objN5);
                }
                bVar = (a0.b) objN5;
                boolean zP11113 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                if (i27 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | zP11113;
                objN6 = mVarA.N();
                if (z15) {
                    objN6 = new Function0() { // from class: i1.z8
                        public final Object invoke() {
                            return C0306f9.A(gdVarT, p0Var, bVar, function0);
                        }
                    };
                    mVarA.G(objN6);
                } else {
                    objN6 = new Function0() { // from class: i1.z8
                        public final Object invoke() {
                            return C0306f9.A(gdVarT, p0Var, bVar, function0);
                        }
                    };
                    mVarA.G(objN6);
                }
                androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function1115, gdVarT, o9Var3, bVar, p0Var, function1116, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                mVar2 = mVarA;
                if (gdVarT.j()) {
                    mVar2.s(748459762);
                    if (i26 <= 256) {
                    }
                    objN7 = mVar2.N();
                    if (z16) {
                        objN7 = new f(gdVarT, null);
                        mVar2.G(objN7);
                    } else {
                        objN7 = new f(gdVarT, null);
                        mVar2.G(objN7);
                    }
                    p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                    mVar2.q();
                } else {
                    mVar2.s(748521266);
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                gdVar2 = gdVarT;
                j11 = j15;
                o9Var2 = o9Var3;
                eVar3 = eVar4;
                f9 = f11;
                z8 = z9;
                x1Var2 = x1Var3;
                j9 = j13;
                j10 = j14;
                f10 = f12;
                function6 = function9;
                function5 = function8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                j9 = j6;
                function5 = function3;
                o9Var2 = o9Var;
                f9 = f8;
                z8 = z6;
                eVar3 = eVar2;
                gdVar2 = gdVarT;
                x1Var2 = x1VarH;
                j10 = j7;
                f10 = f7;
                j11 = j8;
                function6 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.a9
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        z6 = z5;
        if ((i6 & 196608) == 0) {
            x1VarH = x1Var;
            if ((i8 & 32) == 0) {
                i31 = 65536;
            } else {
                i31 = 65536;
            }
            i9 |= i31;
        } else {
            x1VarH = x1Var;
        }
        if ((i6 & 1572864) != 0) {
            if ((i8 & 64) == 0) {
                i30 = 524288;
            } else {
                i30 = 524288;
            }
            i9 |= i30;
        }
        if ((i6 & 12582912) == 0) {
            int i311 = i9;
            if ((i8 & 128) == 0) {
                i29 = 4194304;
            } else {
                i29 = 4194304;
            }
            i14 = i311 | i29;
        } else {
            i14 = i9;
        }
        i15 = i8 & 256;
        if (i15 != 0) {
            i14 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (mVarA.u(f7)) {
                i16 = 67108864;
            } else {
                i16 = 33554432;
            }
            i14 |= i16;
        }
        if ((i6 & 805306368) != 0) {
            if ((i8 & 512) == 0) {
                i28 = 268435456;
            } else {
                i28 = 268435456;
            }
            i14 |= i28;
        }
        i17 = i8 & 1024;
        if (i17 != 0) {
            i18 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (mVarA.P(function2)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i18 = i7 | i19;
        } else {
            i18 = i7;
        }
        if ((i7 & 48) != 0) {
            i18 |= ((i8 & 2048) == 0 || !mVarA.P(function3)) ? 16 : 32;
        }
        i20 = i18;
        i21 = i8 & NotificationCompat.FLAG_BUBBLE;
        if (i21 != 0) {
            i23 = i20 | 384;
        } else {
            i22 = i20;
            if ((i7 & 384) != 0) {
                if (mVarA.changed(o9Var)) {
                    i24 = 256;
                } else {
                    i24 = 128;
                }
                i22 |= i24;
            }
            i23 = i22;
        }
        if ((i8 & 8192) != 0) {
            if ((i7 & 3072) == 0) {
                i23 |= mVarA.P(function4) ? 2048 : 1024;
            }
            if ((i14 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i14 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i32 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        gdVarT = T(false, null, mVarA, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = l0.f13562a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = l0.f13562a.h(mVarA, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = l0.f13562a.f(mVarA, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = l0.f13562a.j(mVarA, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = j2.f13337a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12714a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        o9Var3 = new o9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        o9Var3 = o9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                } else {
                    if (i32 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        gdVarT = T(false, null, mVarA, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = l0.f13562a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = l0.f13562a.h(mVarA, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = l0.f13562a.f(mVarA, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = x3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = l0.f13562a.j(mVarA, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = j2.f13337a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12714a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        o9Var3 = new o9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        o9Var3 = o9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z9 = z6;
                        eVar4 = eVar2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                }
                b0 b0Var15 = b0.DefaultSpatial;
                h0VarB = s9.b(b0Var15, mVarA, 6);
                h0VarB2 = s9.b(b0Var15, mVarA, 6);
                h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
                i26 = (i14 & 896) ^ 384;
                zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
                objN = mVarA.N();
                if (zP) {
                    objN = new Function0() { // from class: i1.w8
                        public final Object invoke() {
                            return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function0() { // from class: i1.w8
                        public final Object invoke() {
                            return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    mVarA.G(objN);
                }
                p008n1.Function0.i((Function0) objN, mVarA, 0);
                objN2 = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN2 == companion.a()) {
                    objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN2);
                }
                p0Var = (p0) objN2;
                boolean zP11114 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
                i27 = i14 & 14;
                if (i27 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zP11114 | z10;
                objN3 = mVarA.N();
                if (z11) {
                    objN3 = new Function0() { // from class: i1.x8
                        public final Object invoke() {
                            return C0306f9.D(gdVarT, p0Var, function0);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: i1.x8
                        public final Object invoke() {
                            return C0306f9.D(gdVarT, p0Var, function0);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function0 function1117 = (Function0) objN3;
                boolean zP11115 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
                if (i27 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zP11115 | z12;
                objN4 = mVarA.N();
                if (z13) {
                    objN4 = new Function1() { // from class: i1.y8
                        public final Object invoke(Object obj) {
                            return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.y8
                        public final Object invoke(Object obj) {
                            return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                }
                Function1 function1118 = (Function1) objN4;
                objN5 = mVarA.N();
                if (objN5 == companion.a()) {
                    objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                    mVarA.G(objN5);
                }
                bVar = (a0.b) objN5;
                boolean zP11116 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
                if (i27 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | zP11116;
                objN6 = mVarA.N();
                if (z15) {
                    objN6 = new Function0() { // from class: i1.z8
                        public final Object invoke() {
                            return C0306f9.A(gdVarT, p0Var, bVar, function0);
                        }
                    };
                    mVarA.G(objN6);
                } else {
                    objN6 = new Function0() { // from class: i1.z8
                        public final Object invoke() {
                            return C0306f9.A(gdVarT, p0Var, bVar, function0);
                        }
                    };
                    mVarA.G(objN6);
                }
                androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function1117, gdVarT, o9Var3, bVar, p0Var, function1118, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
                mVar2 = mVarA;
                if (gdVarT.j()) {
                    mVar2.s(748459762);
                    if (i26 <= 256) {
                    }
                    objN7 = mVar2.N();
                    if (z16) {
                        objN7 = new f(gdVarT, null);
                        mVar2.G(objN7);
                    } else {
                        objN7 = new f(gdVarT, null);
                        mVar2.G(objN7);
                    }
                    p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                    mVar2.q();
                } else {
                    mVar2.s(748521266);
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                gdVar2 = gdVarT;
                j11 = j15;
                o9Var2 = o9Var3;
                eVar3 = eVar4;
                f9 = f11;
                z8 = z9;
                x1Var2 = x1Var3;
                j9 = j13;
                j10 = j14;
                f10 = f12;
                function6 = function9;
                function5 = function8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                j9 = j6;
                function5 = function3;
                o9Var2 = o9Var;
                f9 = f8;
                z8 = z6;
                eVar3 = eVar2;
                gdVar2 = gdVarT;
                x1Var2 = x1VarH;
                j10 = j7;
                f10 = f7;
                j11 = j8;
                function6 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.a9
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i23 |= 3072;
        if ((i14 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (mVarA.e(z7, i14 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i32 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i8 & 4) != 0) {
                    i14 &= -897;
                    gdVarT = T(false, null, mVarA, 0, 3);
                }
                if (i10 != 0) {
                    fK = l0.f13562a.k();
                } else {
                    fK = f8;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if ((i8 & 32) != 0) {
                    i14 &= -458753;
                    x1VarH = l0.f13562a.h(mVarA, 6);
                }
                if ((i8 & 64) != 0) {
                    jF = l0.f13562a.f(mVarA, 6);
                    i14 &= -3670017;
                } else {
                    jF = j6;
                }
                if ((i8 & 128) != 0) {
                    jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                    i14 &= -29360129;
                } else {
                    jG = j7;
                }
                if (i15 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f7;
                }
                if ((i8 & 512) != 0) {
                    j12 = l0.f13562a.j(mVarA, 6);
                    i14 &= -1879048193;
                } else {
                    j12 = j8;
                }
                if (i17 != 0) {
                    function2A = j2.f13337a.a();
                } else {
                    function2A = function2;
                }
                if ((i8 & 2048) != 0) {
                    function7 = a.f12714a;
                    i23 &= -113;
                } else {
                    function7 = function3;
                }
                i25 = i23;
                if (i21 != 0) {
                    f11 = fK;
                    o9Var3 = new o9(false, false, 3, null);
                    f12 = fH;
                    function8 = function7;
                    j13 = jF;
                    z9 = z6;
                    eVar4 = eVar2;
                    x1Var3 = x1VarH;
                    function9 = function2A;
                    j14 = jG;
                    j15 = j12;
                    i23 = i25;
                } else {
                    f11 = fK;
                    o9Var3 = o9Var;
                    f12 = fH;
                    function8 = function7;
                    j13 = jF;
                    z9 = z6;
                    eVar4 = eVar2;
                    x1Var3 = x1VarH;
                    function9 = function2A;
                    j14 = jG;
                    j15 = j12;
                }
            } else {
                if (i32 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i8 & 4) != 0) {
                    i14 &= -897;
                    gdVarT = T(false, null, mVarA, 0, 3);
                }
                if (i10 != 0) {
                    fK = l0.f13562a.k();
                } else {
                    fK = f8;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if ((i8 & 32) != 0) {
                    i14 &= -458753;
                    x1VarH = l0.f13562a.h(mVarA, 6);
                }
                if ((i8 & 64) != 0) {
                    jF = l0.f13562a.f(mVarA, 6);
                    i14 &= -3670017;
                } else {
                    jF = j6;
                }
                if ((i8 & 128) != 0) {
                    jG = h2.g(jF, mVarA, (i14 >> 18) & 14);
                    i14 &= -29360129;
                } else {
                    jG = j7;
                }
                if (i15 != 0) {
                    fH = x3.h.h(0);
                } else {
                    fH = f7;
                }
                if ((i8 & 512) != 0) {
                    j12 = l0.f13562a.j(mVarA, 6);
                    i14 &= -1879048193;
                } else {
                    j12 = j8;
                }
                if (i17 != 0) {
                    function2A = j2.f13337a.a();
                } else {
                    function2A = function2;
                }
                if ((i8 & 2048) != 0) {
                    function7 = a.f12714a;
                    i23 &= -113;
                } else {
                    function7 = function3;
                }
                i25 = i23;
                if (i21 != 0) {
                    f11 = fK;
                    o9Var3 = new o9(false, false, 3, null);
                    f12 = fH;
                    function8 = function7;
                    j13 = jF;
                    z9 = z6;
                    eVar4 = eVar2;
                    x1Var3 = x1VarH;
                    function9 = function2A;
                    j14 = jG;
                    j15 = j12;
                    i23 = i25;
                } else {
                    f11 = fK;
                    o9Var3 = o9Var;
                    f12 = fH;
                    function8 = function7;
                    j13 = jF;
                    z9 = z6;
                    eVar4 = eVar2;
                    x1Var3 = x1VarH;
                    function9 = function2A;
                    j14 = jG;
                    j15 = j12;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
            }
            b0 b0Var16 = b0.DefaultSpatial;
            h0VarB = s9.b(b0Var16, mVarA, 6);
            h0VarB2 = s9.b(b0Var16, mVarA, 6);
            h0VarB3 = s9.b(b0.FastEffects, mVarA, 6);
            i26 = (i14 & 896) ^ 384;
            zP = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(h0VarB2) | mVarA.P(h0VarB3) | mVarA.P(h0VarB);
            objN = mVarA.N();
            if (zP) {
                objN = new Function0() { // from class: i1.w8
                    public final Object invoke() {
                        return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function0() { // from class: i1.w8
                    public final Object invoke() {
                        return C0306f9.z(gdVarT, h0VarB2, h0VarB3, h0VarB);
                    }
                };
                mVarA.G(objN);
            }
            p008n1.Function0.i((Function0) objN, mVarA, 0);
            objN2 = mVarA.N();
            companion = p008n1.m.INSTANCE;
            if (objN2 == companion.a()) {
                objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN2);
            }
            p0Var = (p0) objN2;
            boolean zP11117 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var);
            i27 = i14 & 14;
            if (i27 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zP11117 | z10;
            objN3 = mVarA.N();
            if (z11) {
                objN3 = new Function0() { // from class: i1.x8
                    public final Object invoke() {
                        return C0306f9.D(gdVarT, p0Var, function0);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function0() { // from class: i1.x8
                    public final Object invoke() {
                        return C0306f9.D(gdVarT, p0Var, function0);
                    }
                };
                mVarA.G(objN3);
            }
            Function0 function1119 = (Function0) objN3;
            boolean zP11118 = mVarA.P(p0Var) | ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256);
            if (i27 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zP11118 | z12;
            objN4 = mVarA.N();
            if (z13) {
                objN4 = new Function1() { // from class: i1.y8
                    public final Object invoke(Object obj) {
                        return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                    }
                };
                mVarA.G(objN4);
            } else {
                objN4 = new Function1() { // from class: i1.y8
                    public final Object invoke(Object obj) {
                        return C0306f9.F(p0Var, gdVarT, function0, ((Float) obj).floatValue());
                    }
                };
                mVarA.G(objN4);
            }
            Function1 function11110 = (Function1) objN4;
            objN5 = mVarA.N();
            if (objN5 == companion.a()) {
                objN5 = a0.c.b(0.0f, 0.0f, 2, null);
                mVarA.G(objN5);
            }
            bVar = (a0.b) objN5;
            boolean zP11119 = ((i26 <= 256 && mVarA.changed(gdVarT)) || (i14 & 384) == 256) | mVarA.P(p0Var) | mVarA.P(bVar);
            if (i27 == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z14 | zP11119;
            objN6 = mVarA.N();
            if (z15) {
                objN6 = new Function0() { // from class: i1.z8
                    public final Object invoke() {
                        return C0306f9.A(gdVarT, p0Var, bVar, function0);
                    }
                };
                mVarA.G(objN6);
            } else {
                objN6 = new Function0() { // from class: i1.z8
                    public final Object invoke() {
                        return C0306f9.A(gdVarT, p0Var, bVar, function0);
                    }
                };
                mVarA.G(objN6);
            }
            androidx.compose.material3.m.e((Function0) objN6, j14, o9Var3, bVar, v.e(1010026864, true, new e(j15, function1119, gdVarT, o9Var3, bVar, p0Var, function11110, eVar4, f11, z9, x1Var3, j13, j14, f12, function9, function8, function4), mVarA, 54), mVarA, (i23 & 896) | ((i14 >> 18) & 112) | 24576 | (a0.b.f29o << 9));
            mVar2 = mVarA;
            if (gdVarT.j()) {
                mVar2.s(748459762);
                if (i26 <= 256) {
                }
                objN7 = mVar2.N();
                if (z16) {
                    objN7 = new f(gdVarT, null);
                    mVar2.G(objN7);
                } else {
                    objN7 = new f(gdVarT, null);
                    mVar2.G(objN7);
                }
                p008n1.Function0.g(gdVarT, (Function2) objN7, mVar2, (i14 >> 6) & 14);
                mVar2.q();
            } else {
                mVar2.s(748521266);
                mVar2.q();
            }
            if (w.P()) {
                w.X();
            }
            gdVar2 = gdVarT;
            j11 = j15;
            o9Var2 = o9Var3;
            eVar3 = eVar4;
            f9 = f11;
            z8 = z9;
            x1Var2 = x1Var3;
            j9 = j13;
            j10 = j14;
            f10 = f12;
            function6 = function9;
            function5 = function8;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            j9 = j6;
            function5 = function3;
            o9Var2 = o9Var;
            f9 = f8;
            z8 = z6;
            eVar3 = eVar2;
            gdVar2 = gdVarT;
            x1Var2 = x1VarH;
            j10 = j7;
            f10 = f7;
            j11 = j8;
            function6 = function2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.a9
                public final Object invoke(Object obj, Object obj2) {
                    return C0306f9.C(function0, eVar3, gdVar2, f9, z8, x1Var2, j9, j10, f10, j11, function6, function5, o9Var2, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0122  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:105:0x0131 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x0138  */
    /* JADX WARN: Code duplicated, block: B:111:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0142  */
    /* JADX WARN: Code duplicated, block: B:115:0x014b  */
    /* JADX WARN: Code duplicated, block: B:116:0x014e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0156  */
    /* JADX WARN: Code duplicated, block: B:122:0x015f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0167  */
    /* JADX WARN: Code duplicated, block: B:127:0x0170  */
    /* JADX WARN: Code duplicated, block: B:130:0x0177  */
    /* JADX WARN: Code duplicated, block: B:133:0x0180  */
    /* JADX WARN: Code duplicated, block: B:134:0x0183  */
    /* JADX WARN: Code duplicated, block: B:136:0x0189  */
    /* JADX WARN: Code duplicated, block: B:138:0x0191  */
    /* JADX WARN: Code duplicated, block: B:139:0x0194  */
    /* JADX WARN: Code duplicated, block: B:141:0x019b  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:167:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:169:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:171:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:175:0x0203  */
    /* JADX WARN: Code duplicated, block: B:179:0x0210  */
    /* JADX WARN: Code duplicated, block: B:182:0x0219  */
    /* JADX WARN: Code duplicated, block: B:184:0x022b  */
    /* JADX WARN: Code duplicated, block: B:204:0x026e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x0270  */
    /* JADX WARN: Code duplicated, block: B:208:0x0277  */
    /* JADX WARN: Code duplicated, block: B:209:0x0285  */
    /* JADX WARN: Code duplicated, block: B:211:0x0289  */
    /* JADX WARN: Code duplicated, block: B:213:0x0291  */
    /* JADX WARN: Code duplicated, block: B:214:0x0293  */
    /* JADX WARN: Code duplicated, block: B:217:0x0299  */
    /* JADX WARN: Code duplicated, block: B:218:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:221:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:222:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:225:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:226:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:228:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:229:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:231:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:232:0x02da  */
    /* JADX WARN: Code duplicated, block: B:235:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:236:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:239:0x0306  */
    /* JADX WARN: Code duplicated, block: B:240:0x0311  */
    /* JADX WARN: Code duplicated, block: B:243:0x033d  */
    /* JADX WARN: Code duplicated, block: B:245:0x034f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0355  */
    /* JADX WARN: Code duplicated, block: B:253:0x0362  */
    /* JADX WARN: Code duplicated, block: B:255:0x036a  */
    /* JADX WARN: Code duplicated, block: B:257:0x0381  */
    /* JADX WARN: Code duplicated, block: B:260:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:262:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:266:0x03b2 A[PHI: r42
  0x03b2: PHI (r42v2 long) = (r42v0 long), (r42v3 long) binds: [B:265:0x03b0, B:263:0x03ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:267:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:270:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:272:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:275:0x03db  */
    /* JADX WARN: Code duplicated, block: B:278:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:281:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:282:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:285:0x0400  */
    /* JADX WARN: Code duplicated, block: B:287:0x0408  */
    /* JADX WARN: Code duplicated, block: B:290:0x042f  */
    /* JADX WARN: Code duplicated, block: B:292:0x0437  */
    /* JADX WARN: Code duplicated, block: B:295:0x0471  */
    /* JADX WARN: Code duplicated, block: B:297:0x0477  */
    /* JADX WARN: Code duplicated, block: B:303:0x0484  */
    /* JADX WARN: Code duplicated, block: B:309:0x0491  */
    /* JADX WARN: Code duplicated, block: B:312:0x049a  */
    /* JADX WARN: Code duplicated, block: B:314:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:317:0x0508  */
    /* JADX WARN: Code duplicated, block: B:319:0x051d  */
    /* JADX WARN: Code duplicated, block: B:322:0x053b  */
    /* JADX WARN: Code duplicated, block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x0118  */
    public static final void t(@NotNull final androidx.compose.foundation.layout.v vVar, @NotNull final a0.b<Float, o> bVar, @NotNull final p0 p0Var, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super Float, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable gd gdVar, float f6, boolean z5, @Nullable x1 x1Var, long j6, long j7, float f7, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable Function2<? super p008n1.m, ? super Integer, ? extends u3> function3, @NotNull final Function3<? super f0, ? super p008n1.m, ? super Integer, Unit> function4, @Nullable p008n1.m mVar, final int i6, final int i7, final int i8) {
        int i9;
        p0 p0Var2;
        int i10;
        int i11;
        int i12;
        int i13;
        androidx.compose.ui.e eVar2;
        int i14;
        final gd gdVarT;
        int i15;
        float fK;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        long j8;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z6;
        final boolean z7;
        final long j9;
        final Function2<? super p008n1.m, ? super Integer, Unit> function5;
        final float f8;
        final gd gdVar2;
        final androidx.compose.ui.e eVar3;
        p008n1.m mVar2;
        final x1 x1Var2;
        final long j10;
        final float f9;
        final Function2<? super p008n1.m, ? super Integer, ? extends u3> function6;
        w3 w3VarC;
        int i28;
        boolean z8;
        x1 x1VarH;
        long jF;
        long jG;
        float fG;
        Function2<? super p008n1.m, ? super Integer, Unit> function2B;
        int i29;
        androidx.compose.ui.e eVar4;
        float f10;
        int i30;
        long j11;
        x1 x1Var3;
        Function2<? super p008n1.m, ? super Integer, ? extends u3> function7;
        final String strB;
        androidx.compose.ui.e eVarB;
        int i31;
        long j12;
        boolean z9;
        Object objN;
        boolean z10;
        boolean z11;
        Object objN2;
        boolean zChanged;
        Object objN3;
        boolean z12;
        boolean z13;
        Object objN4;
        boolean z14;
        Object objN5;
        int i32;
        int i33;
        p008n1.m mVarA = mVar.A(-37400432);
        if ((Integer.MIN_VALUE & i8) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (mVarA.changed(vVar) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 1) != 0) {
            i9 |= 48;
        } else if ((i6 & 48) == 0) {
            i9 |= (i6 & 64) == 0 ? mVarA.changed(bVar) : mVarA.P(bVar) ? 32 : 16;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 384) == 0) {
                p0Var2 = p0Var;
                i9 |= mVarA.P(p0Var2) ? 256 : 128;
            }
            if ((i8 & 4) != 0) {
                if ((i6 & 3072) == 0) {
                    if (mVarA.P(function0)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i9 |= i10;
                }
                i11 = 8192;
                if ((i8 & 8) != 0) {
                    i9 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (mVarA.P(function1)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                i13 = i8 & 16;
                if (i13 != 0) {
                    i9 |= 196608;
                    eVar2 = eVar;
                } else {
                    eVar2 = eVar;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.changed(eVar2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                }
                if ((i6 & 1572864) == 0) {
                    gdVarT = gdVar;
                    if ((i8 & 32) == 0 || !mVarA.changed(gdVarT)) {
                        i33 = 524288;
                    } else {
                        i33 = 1048576;
                    }
                    i9 |= i33;
                } else {
                    gdVarT = gdVar;
                }
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 12582912;
                    fK = f6;
                } else {
                    fK = f6;
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(fK)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i9 |= i16;
                    }
                }
                i17 = i8 & 128;
                if (i17 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.t(z5)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i9 |= i18;
                }
                if ((i6 & 805306368) != 0) {
                    i9 |= ((i8 & 256) == 0 || !mVarA.changed(x1Var)) ? 268435456 : 536870912;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 512) == 0) {
                        i19 = i9;
                        int i34 = mVarA.x(j6) ? 4 : 2;
                        i20 = i7 | i34;
                    } else {
                        i19 = i9;
                    }
                    i20 = i7 | i34;
                } else {
                    i19 = i9;
                    i20 = i7;
                }
                if ((i7 & 48) == 0) {
                    j8 = j7;
                    if ((i8 & 1024) == 0 || !mVarA.x(j8)) {
                        i32 = 16;
                    } else {
                        i32 = 32;
                    }
                    i20 |= i32;
                } else {
                    j8 = j7;
                }
                i21 = i20;
                i22 = i8 & 2048;
                if (i22 != 0) {
                    i23 = i21 | 384;
                } else if ((i7 & 384) == 0) {
                    if (mVarA.u(f7)) {
                        i24 = 256;
                    } else {
                        i24 = 128;
                    }
                    i23 = i21 | i24;
                } else {
                    i23 = i21;
                }
                i25 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i25 != 0) {
                    i27 = i23 | 3072;
                } else {
                    i26 = i23;
                    if ((i7 & 3072) == 0) {
                        i27 = i26 | (mVarA.P(function2) ? 2048 : 1024);
                    } else {
                        i27 = i26;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 8192) == 0 && mVarA.P(function3)) {
                        i11 = 16384;
                    }
                    i27 |= i11;
                }
                if ((i8 & 16384) != 0) {
                    if ((i7 & 196608) == 0) {
                        i27 |= mVarA.P(function4) ? 131072 : 65536;
                    }
                    if ((i19 & 306783379) == 306783378 || (i27 & 74899) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA.e(z6, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i8 & 32) != 0) {
                                gdVarT = T(false, null, mVarA, 0, 3);
                                i28 = i19 & (-3670017);
                            }
                            if (i15 != 0) {
                                i28 = i19;
                                fK = l0.f13562a.k();
                            }
                            if (i17 != 0) {
                                z8 = true;
                            } else {
                                z8 = z5;
                            }
                            if ((i8 & 256) != 0) {
                                x1VarH = l0.f13562a.h(mVarA, 6);
                                i28 &= -1879048193;
                            } else {
                                x1VarH = x1Var;
                            }
                            if ((i8 & 512) != 0) {
                                i27 &= -15;
                                jF = l0.f13562a.f(mVarA, 6);
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 1024) != 0) {
                                jG = h2.g(jF, mVarA, i27 & 14);
                                i27 &= -113;
                            } else {
                                jG = j7;
                            }
                            if (i22 != 0) {
                                fG = l0.f13562a.g();
                            } else {
                                fG = f7;
                            }
                            if (i25 != 0) {
                                function2B = j2.f13337a.b();
                            } else {
                                function2B = function2;
                            }
                            if ((i8 & 8192) != 0) {
                                androidx.compose.ui.e eVar5 = eVar2;
                                i29 = i28;
                                eVar4 = eVar5;
                                x1 x1Var4 = x1VarH;
                                function7 = i.f12745a;
                                f10 = fK;
                                j11 = jF;
                                x1Var3 = x1Var4;
                                i30 = i27 & (-57345);
                            } else {
                                androidx.compose.ui.e eVar6 = eVar2;
                                i29 = i28;
                                eVar4 = eVar6;
                                f10 = fK;
                                i30 = i27;
                                j11 = jF;
                                x1Var3 = x1VarH;
                                function7 = function3;
                            }
                        } else {
                            mVarA.n();
                            int i35 = (i8 & 32) != 0 ? i19 & (-3670017) : i19;
                            if ((i8 & 256) != 0) {
                                i35 &= -1879048193;
                            }
                            if ((i8 & 512) != 0) {
                                i27 &= -15;
                            }
                            if ((i8 & 1024) != 0) {
                                i27 &= -113;
                            }
                            if ((i8 & 8192) != 0) {
                                i27 &= -57345;
                            }
                            androidx.compose.ui.e eVar7 = eVar2;
                            i29 = i35;
                            eVar4 = eVar7;
                            z8 = z5;
                            fG = f7;
                            function2B = function2;
                            function7 = function3;
                            jG = j8;
                            f10 = fK;
                            i30 = i27;
                            x1Var3 = x1Var;
                            j11 = j6;
                        }
                        mVarA.H();
                        float f11 = fG;
                        if (w.P()) {
                            w.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                        }
                        a2.Companion companion = a2.INSTANCE;
                        strB = b2.b(a2.a(wa.m3c_bottom_sheet_pane_title), mVarA, 0);
                        androidx.compose.ui.e eVar8 = eVar4;
                        int i36 = i30;
                        androidx.compose.ui.e eVarH = i3.h(i3.y(vVar.h(eVar4, b2.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                        if (z8) {
                            mVarA.s(-1582035383);
                            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                            z14 = (((i29 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(gdVarT)) || (i29 & 1572864) == 1048576;
                            objN5 = mVarA.N();
                            if (z14 || objN5 == p008n1.m.INSTANCE.a()) {
                                objN5 = bd.f(gdVarT, j1.Vertical, function1);
                                mVarA.G(objN5);
                            }
                            eVarB = androidx.compose.ui.input.nestedscroll.a.b(companion2, (s2.a) objN5, null, 2, null);
                            mVarA.q();
                        } else {
                            mVarA.s(-1582020872);
                            mVarA.q();
                            eVarB = androidx.compose.ui.e.INSTANCE;
                        }
                        androidx.compose.ui.e eVarThen = eVarH.then(eVarB);
                        x<id> xVarH = gdVarT.h();
                        j1 j1Var = j1.Vertical;
                        i31 = (i29 & 3670016) ^ 1572864;
                        if (i31 > 1048576 || !mVarA.changed(gdVarT)) {
                            j12 = j11;
                            if ((i29 & 1572864) != 1048576) {
                                z9 = false;
                            }
                            objN = mVarA.N();
                            if (z9 || objN == p008n1.m.INSTANCE.a()) {
                                objN = new Function2() { // from class: i1.q8
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            androidx.compose.ui.e eVarE = androidx.compose.material3.internal.b.e(eVarThen, xVarH, j1Var, (Function2) objN);
                            v0 draggableState = gdVarT.h().getDraggableState();
                            if (z8 || !gdVarT.p()) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            boolean z15 = gdVarT.h().z();
                            if ((i29 & 57344) == 16384) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objN2 = mVarA.N();
                            if (z11 || objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new j(function1, null);
                                mVarA.G(objN2);
                            }
                            androidx.compose.ui.e eVarI = C0305u0.i(eVarE, draggableState, j1Var, z10, null, z15, null, (Function3) objN2, false, 168, null);
                            zChanged = mVarA.changed(strB);
                            objN3 = mVarA.N();
                            if (zChanged || objN3 == p008n1.m.INSTANCE.a()) {
                                objN3 = new Function1() { // from class: i1.r8
                                    public final Object invoke(Object obj) {
                                        return C0306f9.w(strB, (g0) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            androidx.compose.ui.e eVarD = z3.d(u.f(eVarI, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
                            boolean z16 = (i31 <= 1048576 && mVarA.changed(gdVarT)) || (i29 & 1572864) == 1048576;
                            if ((i29 & 112) != 32 || ((i29 & 64) != 0 && mVarA.P(bVar))) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            z13 = z16 | z12;
                            objN4 = mVarA.N();
                            if (z13 || objN4 == p008n1.m.INSTANCE.a()) {
                                objN4 = new Function1() { // from class: i1.s8
                                    public final Object invoke(Object obj) {
                                        return C0306f9.x(gdVarT, bVar, (x0) obj);
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            gd gdVar3 = gdVarT;
                            boolean z17 = z8;
                            Function2<? super p008n1.m, ? super Integer, ? extends u3> function8 = function7;
                            Function2<? super p008n1.m, ? super Integer, Unit> function9 = function2B;
                            int i37 = i36 << 6;
                            x1 x1Var5 = x1Var3;
                            long j13 = jG;
                            gf.c(p0.h(w0.a(eVarD, (Function1) objN4), gdVarT), x1Var5, j12, j13, f11, 0.0f, null, v.e(728743275, true, new k(function8, bVar, gdVar3, function9, function4, function0, p0Var2, z17), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i37 & 896) | (i37 & 7168) | (57344 & i37), 96);
                            if (w.P()) {
                                w.X();
                            }
                            z7 = z17;
                            gdVar2 = gdVar3;
                            function5 = function9;
                            x1Var2 = x1Var5;
                            f9 = f11;
                            mVar2 = mVarA;
                            f8 = f10;
                            function6 = function8;
                            j9 = j13;
                            eVar3 = eVar8;
                            j10 = j12;
                        } else {
                            j12 = j11;
                        }
                        z9 = true;
                        objN = mVarA.N();
                        if (z9) {
                            objN = new Function2() { // from class: i1.q8
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                                }
                            };
                            mVarA.G(objN);
                        } else {
                            objN = new Function2() { // from class: i1.q8
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                                }
                            };
                            mVarA.G(objN);
                        }
                        androidx.compose.ui.e eVarE2 = androidx.compose.material3.internal.b.e(eVarThen, xVarH, j1Var, (Function2) objN);
                        v0 draggableState2 = gdVarT.h().getDraggableState();
                        if (z8) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        boolean z18 = gdVarT.h().z();
                        if ((i29 & 57344) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objN2 = mVarA.N();
                        if (z11) {
                            objN2 = new j(function1, null);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new j(function1, null);
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarI2 = C0305u0.i(eVarE2, draggableState2, j1Var, z10, null, z18, null, (Function3) objN2, false, 168, null);
                        zChanged = mVarA.changed(strB);
                        objN3 = mVarA.N();
                        if (zChanged) {
                            objN3 = new Function1() { // from class: i1.r8
                                public final Object invoke(Object obj) {
                                    return C0306f9.w(strB, (g0) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: i1.r8
                                public final Object invoke(Object obj) {
                                    return C0306f9.w(strB, (g0) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        androidx.compose.ui.e eVarD2 = z3.d(u.f(eVarI2, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
                        if (i31 <= 1048576) {
                        }
                        if ((i29 & 112) != 32) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        z13 = z16 | z12;
                        objN4 = mVarA.N();
                        if (z13) {
                            objN4 = new Function1() { // from class: i1.s8
                                public final Object invoke(Object obj) {
                                    return C0306f9.x(gdVarT, bVar, (x0) obj);
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.s8
                                public final Object invoke(Object obj) {
                                    return C0306f9.x(gdVarT, bVar, (x0) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        gd gdVar4 = gdVarT;
                        boolean z19 = z8;
                        Function2<? super p008n1.m, ? super Integer, ? extends u3> function10 = function7;
                        Function2<? super p008n1.m, ? super Integer, Unit> function11 = function2B;
                        int i38 = i36 << 6;
                        x1 x1Var6 = x1Var3;
                        long j14 = jG;
                        gf.c(p0.h(w0.a(eVarD2, (Function1) objN4), gdVarT), x1Var6, j12, j14, f11, 0.0f, null, v.e(728743275, true, new k(function10, bVar, gdVar4, function11, function4, function0, p0Var2, z19), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i38 & 896) | (i38 & 7168) | (57344 & i38), 96);
                        if (w.P()) {
                            w.X();
                        }
                        z7 = z19;
                        gdVar2 = gdVar4;
                        function5 = function11;
                        x1Var2 = x1Var6;
                        f9 = f11;
                        mVar2 = mVarA;
                        f8 = f10;
                        function6 = function10;
                        j9 = j14;
                        eVar3 = eVar8;
                        j10 = j12;
                    } else {
                        mVarA.n();
                        z7 = z5;
                        j9 = j7;
                        function5 = function2;
                        f8 = fK;
                        gdVar2 = gdVarT;
                        eVar3 = eVar2;
                        mVar2 = mVarA;
                        x1Var2 = x1Var;
                        j10 = j6;
                        f9 = f7;
                        function6 = function3;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.t8
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.y(vVar, bVar, p0Var, function0, function1, eVar3, gdVar2, f8, z7, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 |= 196608;
                if ((i19 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (mVarA.e(z6, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            gdVarT = T(false, null, mVarA, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = l0.f13562a.k();
                        }
                        if (i17 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = l0.f13562a.h(mVarA, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = l0.f13562a.f(mVarA, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = h2.g(jF, mVarA, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = l0.f13562a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = j2.f13337a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            androidx.compose.ui.e eVar9 = eVar2;
                            i29 = i28;
                            eVar4 = eVar9;
                            x1 x1Var7 = x1VarH;
                            function7 = i.f12745a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var7;
                            i30 = i27 & (-57345);
                        } else {
                            androidx.compose.ui.e eVar10 = eVar2;
                            i29 = i28;
                            eVar4 = eVar10;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            gdVarT = T(false, null, mVarA, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = l0.f13562a.k();
                        }
                        if (i17 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = l0.f13562a.h(mVarA, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = l0.f13562a.f(mVarA, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = h2.g(jF, mVarA, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = l0.f13562a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = j2.f13337a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            androidx.compose.ui.e eVar11 = eVar2;
                            i29 = i28;
                            eVar4 = eVar11;
                            x1 x1Var8 = x1VarH;
                            function7 = i.f12745a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var8;
                            i30 = i27 & (-57345);
                        } else {
                            androidx.compose.ui.e eVar12 = eVar2;
                            i29 = i28;
                            eVar4 = eVar12;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    }
                    mVarA.H();
                    float f12 = fG;
                    if (w.P()) {
                        w.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                    }
                    a2.Companion companion3 = a2.INSTANCE;
                    strB = b2.b(a2.a(wa.m3c_bottom_sheet_pane_title), mVarA, 0);
                    androidx.compose.ui.e eVar13 = eVar4;
                    int i39 = i30;
                    androidx.compose.ui.e eVarH2 = i3.h(i3.y(vVar.h(eVar4, b2.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                    if (z8) {
                        mVarA.s(-1582035383);
                        androidx.compose.ui.e.Companion companion4 = androidx.compose.ui.e.INSTANCE;
                        if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                        }
                        objN5 = mVarA.N();
                        if (z14) {
                            objN5 = bd.f(gdVarT, j1.Vertical, function1);
                            mVarA.G(objN5);
                        } else {
                            objN5 = bd.f(gdVarT, j1.Vertical, function1);
                            mVarA.G(objN5);
                        }
                        eVarB = androidx.compose.ui.input.nestedscroll.a.b(companion4, (s2.a) objN5, null, 2, null);
                        mVarA.q();
                    } else {
                        mVarA.s(-1582020872);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarThen2 = eVarH2.then(eVarB);
                    x<id> xVarH2 = gdVarT.h();
                    j1 j1Var2 = j1.Vertical;
                    i31 = (i29 & 3670016) ^ 1572864;
                    if (i31 > 1048576) {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    } else {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    }
                    objN = mVarA.N();
                    if (z9) {
                        objN = new Function2() { // from class: i1.q8
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function2() { // from class: i1.q8
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarE3 = androidx.compose.material3.internal.b.e(eVarThen2, xVarH2, j1Var2, (Function2) objN);
                    v0 draggableState3 = gdVarT.h().getDraggableState();
                    if (z8) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    boolean z110 = gdVarT.h().z();
                    if ((i29 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVarA.N();
                    if (z11) {
                        objN2 = new j(function1, null);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new j(function1, null);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarI3 = C0305u0.i(eVarE3, draggableState3, j1Var2, z10, null, z110, null, (Function3) objN2, false, 168, null);
                    zChanged = mVarA.changed(strB);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.r8
                            public final Object invoke(Object obj) {
                                return C0306f9.w(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.r8
                            public final Object invoke(Object obj) {
                                return C0306f9.w(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    androidx.compose.ui.e eVarD3 = z3.d(u.f(eVarI3, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
                    if (i31 <= 1048576) {
                    }
                    if ((i29 & 112) != 32) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    z13 = z16 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.s8
                            public final Object invoke(Object obj) {
                                return C0306f9.x(gdVarT, bVar, (x0) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.s8
                            public final Object invoke(Object obj) {
                                return C0306f9.x(gdVarT, bVar, (x0) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    gd gdVar5 = gdVarT;
                    boolean z111 = z8;
                    Function2<? super p008n1.m, ? super Integer, ? extends u3> function12 = function7;
                    Function2<? super p008n1.m, ? super Integer, Unit> function13 = function2B;
                    int i310 = i39 << 6;
                    x1 x1Var9 = x1Var3;
                    long j15 = jG;
                    gf.c(p0.h(w0.a(eVarD3, (Function1) objN4), gdVarT), x1Var9, j12, j15, f12, 0.0f, null, v.e(728743275, true, new k(function12, bVar, gdVar5, function13, function4, function0, p0Var2, z111), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i310 & 896) | (i310 & 7168) | (57344 & i310), 96);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z111;
                    gdVar2 = gdVar5;
                    function5 = function13;
                    x1Var2 = x1Var9;
                    f9 = f12;
                    mVar2 = mVarA;
                    f8 = f10;
                    function6 = function12;
                    j9 = j15;
                    eVar3 = eVar13;
                    j10 = j12;
                } else {
                    mVarA.n();
                    z7 = z5;
                    j9 = j7;
                    function5 = function2;
                    f8 = fK;
                    gdVar2 = gdVarT;
                    eVar3 = eVar2;
                    mVar2 = mVarA;
                    x1Var2 = x1Var;
                    j10 = j6;
                    f9 = f7;
                    function6 = function3;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.t8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.y(vVar, bVar, p0Var, function0, function1, eVar3, gdVar2, f8, z7, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            i11 = 8192;
            if ((i8 & 8) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA.P(function1)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            i13 = i8 & 16;
            if (i13 != 0) {
                i9 |= 196608;
                eVar2 = eVar;
            } else {
                eVar2 = eVar;
                if ((i6 & 196608) == 0) {
                    if (mVarA.changed(eVar2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 1572864) == 0) {
                gdVarT = gdVar;
                if ((i8 & 32) == 0) {
                    i33 = 524288;
                } else {
                    i33 = 524288;
                }
                i9 |= i33;
            } else {
                gdVarT = gdVar;
            }
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 12582912;
                fK = f6;
            } else {
                fK = f6;
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(fK)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i9 |= i16;
                }
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.t(z5)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i9 |= i18;
            }
            if ((i6 & 805306368) != 0) {
                i9 |= ((i8 & 256) == 0 || !mVarA.changed(x1Var)) ? 268435456 : 536870912;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 512) == 0) {
                    i19 = i9;
                    if (mVarA.x(j6)) {
                    }
                    i20 = i7 | i34;
                } else {
                    i19 = i9;
                }
                i20 = i7 | i34;
            } else {
                i19 = i9;
                i20 = i7;
            }
            if ((i7 & 48) == 0) {
                j8 = j7;
                if ((i8 & 1024) == 0) {
                    i32 = 16;
                } else {
                    i32 = 16;
                }
                i20 |= i32;
            } else {
                j8 = j7;
            }
            i21 = i20;
            i22 = i8 & 2048;
            if (i22 != 0) {
                i23 = i21 | 384;
            } else if ((i7 & 384) == 0) {
                if (mVarA.u(f7)) {
                    i24 = 256;
                } else {
                    i24 = 128;
                }
                i23 = i21 | i24;
            } else {
                i23 = i21;
            }
            i25 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i25 != 0) {
                i27 = i23 | 3072;
            } else {
                i26 = i23;
                if ((i7 & 3072) == 0) {
                    i27 = i26 | (mVarA.P(function2) ? 2048 : 1024);
                } else {
                    i27 = i26;
                }
            }
            if ((i7 & 24576) != 0) {
                if ((i8 & 8192) == 0) {
                    i11 = 16384;
                }
                i27 |= i11;
            }
            if ((i8 & 16384) != 0) {
                if ((i7 & 196608) == 0) {
                    i27 |= mVarA.P(function4) ? 131072 : 65536;
                }
                if ((i19 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (mVarA.e(z6, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            gdVarT = T(false, null, mVarA, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = l0.f13562a.k();
                        }
                        if (i17 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = l0.f13562a.h(mVarA, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = l0.f13562a.f(mVarA, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = h2.g(jF, mVarA, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = l0.f13562a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = j2.f13337a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            androidx.compose.ui.e eVar14 = eVar2;
                            i29 = i28;
                            eVar4 = eVar14;
                            x1 x1Var10 = x1VarH;
                            function7 = i.f12745a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var10;
                            i30 = i27 & (-57345);
                        } else {
                            androidx.compose.ui.e eVar15 = eVar2;
                            i29 = i28;
                            eVar4 = eVar15;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            gdVarT = T(false, null, mVarA, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = l0.f13562a.k();
                        }
                        if (i17 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = l0.f13562a.h(mVarA, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = l0.f13562a.f(mVarA, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = h2.g(jF, mVarA, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = l0.f13562a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = j2.f13337a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            androidx.compose.ui.e eVar16 = eVar2;
                            i29 = i28;
                            eVar4 = eVar16;
                            x1 x1Var11 = x1VarH;
                            function7 = i.f12745a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var11;
                            i30 = i27 & (-57345);
                        } else {
                            androidx.compose.ui.e eVar17 = eVar2;
                            i29 = i28;
                            eVar4 = eVar17;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    }
                    mVarA.H();
                    float f13 = fG;
                    if (w.P()) {
                        w.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                    }
                    a2.Companion companion5 = a2.INSTANCE;
                    strB = b2.b(a2.a(wa.m3c_bottom_sheet_pane_title), mVarA, 0);
                    androidx.compose.ui.e eVar18 = eVar4;
                    int i311 = i30;
                    androidx.compose.ui.e eVarH3 = i3.h(i3.y(vVar.h(eVar4, b2.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                    if (z8) {
                        mVarA.s(-1582035383);
                        androidx.compose.ui.e.Companion companion6 = androidx.compose.ui.e.INSTANCE;
                        if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                        }
                        objN5 = mVarA.N();
                        if (z14) {
                            objN5 = bd.f(gdVarT, j1.Vertical, function1);
                            mVarA.G(objN5);
                        } else {
                            objN5 = bd.f(gdVarT, j1.Vertical, function1);
                            mVarA.G(objN5);
                        }
                        eVarB = androidx.compose.ui.input.nestedscroll.a.b(companion6, (s2.a) objN5, null, 2, null);
                        mVarA.q();
                    } else {
                        mVarA.s(-1582020872);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarThen3 = eVarH3.then(eVarB);
                    x<id> xVarH3 = gdVarT.h();
                    j1 j1Var3 = j1.Vertical;
                    i31 = (i29 & 3670016) ^ 1572864;
                    if (i31 > 1048576) {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    } else {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    }
                    objN = mVarA.N();
                    if (z9) {
                        objN = new Function2() { // from class: i1.q8
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function2() { // from class: i1.q8
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarE4 = androidx.compose.material3.internal.b.e(eVarThen3, xVarH3, j1Var3, (Function2) objN);
                    v0 draggableState4 = gdVarT.h().getDraggableState();
                    if (z8) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    boolean z112 = gdVarT.h().z();
                    if ((i29 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVarA.N();
                    if (z11) {
                        objN2 = new j(function1, null);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new j(function1, null);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarI4 = C0305u0.i(eVarE4, draggableState4, j1Var3, z10, null, z112, null, (Function3) objN2, false, 168, null);
                    zChanged = mVarA.changed(strB);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.r8
                            public final Object invoke(Object obj) {
                                return C0306f9.w(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.r8
                            public final Object invoke(Object obj) {
                                return C0306f9.w(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    androidx.compose.ui.e eVarD4 = z3.d(u.f(eVarI4, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
                    if (i31 <= 1048576) {
                    }
                    if ((i29 & 112) != 32) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    z13 = z16 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.s8
                            public final Object invoke(Object obj) {
                                return C0306f9.x(gdVarT, bVar, (x0) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.s8
                            public final Object invoke(Object obj) {
                                return C0306f9.x(gdVarT, bVar, (x0) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    gd gdVar6 = gdVarT;
                    boolean z113 = z8;
                    Function2<? super p008n1.m, ? super Integer, ? extends u3> function14 = function7;
                    Function2<? super p008n1.m, ? super Integer, Unit> function15 = function2B;
                    int i312 = i311 << 6;
                    x1 x1Var12 = x1Var3;
                    long j16 = jG;
                    gf.c(p0.h(w0.a(eVarD4, (Function1) objN4), gdVarT), x1Var12, j12, j16, f13, 0.0f, null, v.e(728743275, true, new k(function14, bVar, gdVar6, function15, function4, function0, p0Var2, z113), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i312 & 896) | (i312 & 7168) | (57344 & i312), 96);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z113;
                    gdVar2 = gdVar6;
                    function5 = function15;
                    x1Var2 = x1Var12;
                    f9 = f13;
                    mVar2 = mVarA;
                    f8 = f10;
                    function6 = function14;
                    j9 = j16;
                    eVar3 = eVar18;
                    j10 = j12;
                } else {
                    mVarA.n();
                    z7 = z5;
                    j9 = j7;
                    function5 = function2;
                    f8 = fK;
                    gdVar2 = gdVarT;
                    eVar3 = eVar2;
                    mVar2 = mVarA;
                    x1Var2 = x1Var;
                    j10 = j6;
                    f9 = f7;
                    function6 = function3;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.t8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.y(vVar, bVar, p0Var, function0, function1, eVar3, gdVar2, f8, z7, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 196608;
            if ((i19 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (mVarA.e(z6, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        gdVarT = T(false, null, mVarA, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = l0.f13562a.k();
                    }
                    if (i17 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = l0.f13562a.h(mVarA, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = l0.f13562a.f(mVarA, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = h2.g(jF, mVarA, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = l0.f13562a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = j2.f13337a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        androidx.compose.ui.e eVar19 = eVar2;
                        i29 = i28;
                        eVar4 = eVar19;
                        x1 x1Var13 = x1VarH;
                        function7 = i.f12745a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var13;
                        i30 = i27 & (-57345);
                    } else {
                        androidx.compose.ui.e eVar110 = eVar2;
                        i29 = i28;
                        eVar4 = eVar110;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        gdVarT = T(false, null, mVarA, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = l0.f13562a.k();
                    }
                    if (i17 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = l0.f13562a.h(mVarA, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = l0.f13562a.f(mVarA, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = h2.g(jF, mVarA, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = l0.f13562a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = j2.f13337a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        androidx.compose.ui.e eVar111 = eVar2;
                        i29 = i28;
                        eVar4 = eVar111;
                        x1 x1Var14 = x1VarH;
                        function7 = i.f12745a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var14;
                        i30 = i27 & (-57345);
                    } else {
                        androidx.compose.ui.e eVar112 = eVar2;
                        i29 = i28;
                        eVar4 = eVar112;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                }
                mVarA.H();
                float f14 = fG;
                if (w.P()) {
                    w.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                }
                a2.Companion companion7 = a2.INSTANCE;
                strB = b2.b(a2.a(wa.m3c_bottom_sheet_pane_title), mVarA, 0);
                androidx.compose.ui.e eVar113 = eVar4;
                int i313 = i30;
                androidx.compose.ui.e eVarH4 = i3.h(i3.y(vVar.h(eVar4, b2.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                if (z8) {
                    mVarA.s(-1582035383);
                    androidx.compose.ui.e.Companion companion8 = androidx.compose.ui.e.INSTANCE;
                    if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                    }
                    objN5 = mVarA.N();
                    if (z14) {
                        objN5 = bd.f(gdVarT, j1.Vertical, function1);
                        mVarA.G(objN5);
                    } else {
                        objN5 = bd.f(gdVarT, j1.Vertical, function1);
                        mVarA.G(objN5);
                    }
                    eVarB = androidx.compose.ui.input.nestedscroll.a.b(companion8, (s2.a) objN5, null, 2, null);
                    mVarA.q();
                } else {
                    mVarA.s(-1582020872);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarThen4 = eVarH4.then(eVarB);
                x<id> xVarH4 = gdVarT.h();
                j1 j1Var4 = j1.Vertical;
                i31 = (i29 & 3670016) ^ 1572864;
                if (i31 > 1048576) {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } else {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                objN = mVarA.N();
                if (z9) {
                    objN = new Function2() { // from class: i1.q8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function2() { // from class: i1.q8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarE5 = androidx.compose.material3.internal.b.e(eVarThen4, xVarH4, j1Var4, (Function2) objN);
                v0 draggableState5 = gdVarT.h().getDraggableState();
                if (z8) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                boolean z114 = gdVarT.h().z();
                if ((i29 & 57344) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objN2 = mVarA.N();
                if (z11) {
                    objN2 = new j(function1, null);
                    mVarA.G(objN2);
                } else {
                    objN2 = new j(function1, null);
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarI5 = C0305u0.i(eVarE5, draggableState5, j1Var4, z10, null, z114, null, (Function3) objN2, false, 168, null);
                zChanged = mVarA.changed(strB);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.r8
                        public final Object invoke(Object obj) {
                            return C0306f9.w(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.r8
                        public final Object invoke(Object obj) {
                            return C0306f9.w(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                androidx.compose.ui.e eVarD5 = z3.d(u.f(eVarI5, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
                if (i31 <= 1048576) {
                }
                if ((i29 & 112) != 32) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                z13 = z16 | z12;
                objN4 = mVarA.N();
                if (z13) {
                    objN4 = new Function1() { // from class: i1.s8
                        public final Object invoke(Object obj) {
                            return C0306f9.x(gdVarT, bVar, (x0) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.s8
                        public final Object invoke(Object obj) {
                            return C0306f9.x(gdVarT, bVar, (x0) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                gd gdVar7 = gdVarT;
                boolean z115 = z8;
                Function2<? super p008n1.m, ? super Integer, ? extends u3> function16 = function7;
                Function2<? super p008n1.m, ? super Integer, Unit> function17 = function2B;
                int i314 = i313 << 6;
                x1 x1Var15 = x1Var3;
                long j17 = jG;
                gf.c(p0.h(w0.a(eVarD5, (Function1) objN4), gdVarT), x1Var15, j12, j17, f14, 0.0f, null, v.e(728743275, true, new k(function16, bVar, gdVar7, function17, function4, function0, p0Var2, z115), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i314 & 896) | (i314 & 7168) | (57344 & i314), 96);
                if (w.P()) {
                    w.X();
                }
                z7 = z115;
                gdVar2 = gdVar7;
                function5 = function17;
                x1Var2 = x1Var15;
                f9 = f14;
                mVar2 = mVarA;
                f8 = f10;
                function6 = function16;
                j9 = j17;
                eVar3 = eVar113;
                j10 = j12;
            } else {
                mVarA.n();
                z7 = z5;
                j9 = j7;
                function5 = function2;
                f8 = fK;
                gdVar2 = gdVarT;
                eVar3 = eVar2;
                mVar2 = mVarA;
                x1Var2 = x1Var;
                j10 = j6;
                f9 = f7;
                function6 = function3;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.t8
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.y(vVar, bVar, p0Var, function0, function1, eVar3, gdVar2, f8, z7, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        p0Var2 = p0Var;
        if ((i8 & 4) != 0) {
            if ((i6 & 3072) == 0) {
                if (mVarA.P(function0)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i9 |= i10;
            }
            i11 = 8192;
            if ((i8 & 8) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA.P(function1)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            i13 = i8 & 16;
            if (i13 != 0) {
                i9 |= 196608;
                eVar2 = eVar;
            } else {
                eVar2 = eVar;
                if ((i6 & 196608) == 0) {
                    if (mVarA.changed(eVar2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 1572864) == 0) {
                gdVarT = gdVar;
                if ((i8 & 32) == 0) {
                    i33 = 524288;
                } else {
                    i33 = 524288;
                }
                i9 |= i33;
            } else {
                gdVarT = gdVar;
            }
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 12582912;
                fK = f6;
            } else {
                fK = f6;
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(fK)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i9 |= i16;
                }
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.t(z5)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i9 |= i18;
            }
            if ((i6 & 805306368) != 0) {
                i9 |= ((i8 & 256) == 0 || !mVarA.changed(x1Var)) ? 268435456 : 536870912;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 512) == 0) {
                    i19 = i9;
                    if (mVarA.x(j6)) {
                    }
                    i20 = i7 | i34;
                } else {
                    i19 = i9;
                }
                i20 = i7 | i34;
            } else {
                i19 = i9;
                i20 = i7;
            }
            if ((i7 & 48) == 0) {
                j8 = j7;
                if ((i8 & 1024) == 0) {
                    i32 = 16;
                } else {
                    i32 = 16;
                }
                i20 |= i32;
            } else {
                j8 = j7;
            }
            i21 = i20;
            i22 = i8 & 2048;
            if (i22 != 0) {
                i23 = i21 | 384;
            } else if ((i7 & 384) == 0) {
                if (mVarA.u(f7)) {
                    i24 = 256;
                } else {
                    i24 = 128;
                }
                i23 = i21 | i24;
            } else {
                i23 = i21;
            }
            i25 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i25 != 0) {
                i27 = i23 | 3072;
            } else {
                i26 = i23;
                if ((i7 & 3072) == 0) {
                    i27 = i26 | (mVarA.P(function2) ? 2048 : 1024);
                } else {
                    i27 = i26;
                }
            }
            if ((i7 & 24576) != 0) {
                if ((i8 & 8192) == 0) {
                    i11 = 16384;
                }
                i27 |= i11;
            }
            if ((i8 & 16384) != 0) {
                if ((i7 & 196608) == 0) {
                    i27 |= mVarA.P(function4) ? 131072 : 65536;
                }
                if ((i19 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (mVarA.e(z6, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            gdVarT = T(false, null, mVarA, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = l0.f13562a.k();
                        }
                        if (i17 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = l0.f13562a.h(mVarA, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = l0.f13562a.f(mVarA, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = h2.g(jF, mVarA, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = l0.f13562a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = j2.f13337a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            androidx.compose.ui.e eVar114 = eVar2;
                            i29 = i28;
                            eVar4 = eVar114;
                            x1 x1Var16 = x1VarH;
                            function7 = i.f12745a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var16;
                            i30 = i27 & (-57345);
                        } else {
                            androidx.compose.ui.e eVar115 = eVar2;
                            i29 = i28;
                            eVar4 = eVar115;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            gdVarT = T(false, null, mVarA, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = l0.f13562a.k();
                        }
                        if (i17 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = l0.f13562a.h(mVarA, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = l0.f13562a.f(mVarA, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = h2.g(jF, mVarA, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = l0.f13562a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = j2.f13337a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            androidx.compose.ui.e eVar116 = eVar2;
                            i29 = i28;
                            eVar4 = eVar116;
                            x1 x1Var17 = x1VarH;
                            function7 = i.f12745a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var17;
                            i30 = i27 & (-57345);
                        } else {
                            androidx.compose.ui.e eVar117 = eVar2;
                            i29 = i28;
                            eVar4 = eVar117;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    }
                    mVarA.H();
                    float f15 = fG;
                    if (w.P()) {
                        w.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                    }
                    a2.Companion companion9 = a2.INSTANCE;
                    strB = b2.b(a2.a(wa.m3c_bottom_sheet_pane_title), mVarA, 0);
                    androidx.compose.ui.e eVar118 = eVar4;
                    int i315 = i30;
                    androidx.compose.ui.e eVarH5 = i3.h(i3.y(vVar.h(eVar4, b2.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                    if (z8) {
                        mVarA.s(-1582035383);
                        androidx.compose.ui.e.Companion companion10 = androidx.compose.ui.e.INSTANCE;
                        if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                        }
                        objN5 = mVarA.N();
                        if (z14) {
                            objN5 = bd.f(gdVarT, j1.Vertical, function1);
                            mVarA.G(objN5);
                        } else {
                            objN5 = bd.f(gdVarT, j1.Vertical, function1);
                            mVarA.G(objN5);
                        }
                        eVarB = androidx.compose.ui.input.nestedscroll.a.b(companion10, (s2.a) objN5, null, 2, null);
                        mVarA.q();
                    } else {
                        mVarA.s(-1582020872);
                        mVarA.q();
                        eVarB = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarThen5 = eVarH5.then(eVarB);
                    x<id> xVarH5 = gdVarT.h();
                    j1 j1Var5 = j1.Vertical;
                    i31 = (i29 & 3670016) ^ 1572864;
                    if (i31 > 1048576) {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    } else {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    }
                    objN = mVarA.N();
                    if (z9) {
                        objN = new Function2() { // from class: i1.q8
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function2() { // from class: i1.q8
                            public final Object invoke(Object obj, Object obj2) {
                                return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarE6 = androidx.compose.material3.internal.b.e(eVarThen5, xVarH5, j1Var5, (Function2) objN);
                    v0 draggableState6 = gdVarT.h().getDraggableState();
                    if (z8) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    boolean z116 = gdVarT.h().z();
                    if ((i29 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVarA.N();
                    if (z11) {
                        objN2 = new j(function1, null);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new j(function1, null);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarI6 = C0305u0.i(eVarE6, draggableState6, j1Var5, z10, null, z116, null, (Function3) objN2, false, 168, null);
                    zChanged = mVarA.changed(strB);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.r8
                            public final Object invoke(Object obj) {
                                return C0306f9.w(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.r8
                            public final Object invoke(Object obj) {
                                return C0306f9.w(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    androidx.compose.ui.e eVarD6 = z3.d(u.f(eVarI6, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
                    if (i31 <= 1048576) {
                    }
                    if ((i29 & 112) != 32) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    z13 = z16 | z12;
                    objN4 = mVarA.N();
                    if (z13) {
                        objN4 = new Function1() { // from class: i1.s8
                            public final Object invoke(Object obj) {
                                return C0306f9.x(gdVarT, bVar, (x0) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.s8
                            public final Object invoke(Object obj) {
                                return C0306f9.x(gdVarT, bVar, (x0) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    gd gdVar8 = gdVarT;
                    boolean z117 = z8;
                    Function2<? super p008n1.m, ? super Integer, ? extends u3> function18 = function7;
                    Function2<? super p008n1.m, ? super Integer, Unit> function19 = function2B;
                    int i316 = i315 << 6;
                    x1 x1Var18 = x1Var3;
                    long j18 = jG;
                    gf.c(p0.h(w0.a(eVarD6, (Function1) objN4), gdVarT), x1Var18, j12, j18, f15, 0.0f, null, v.e(728743275, true, new k(function18, bVar, gdVar8, function19, function4, function0, p0Var2, z117), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i316 & 896) | (i316 & 7168) | (57344 & i316), 96);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z117;
                    gdVar2 = gdVar8;
                    function5 = function19;
                    x1Var2 = x1Var18;
                    f9 = f15;
                    mVar2 = mVarA;
                    f8 = f10;
                    function6 = function18;
                    j9 = j18;
                    eVar3 = eVar118;
                    j10 = j12;
                } else {
                    mVarA.n();
                    z7 = z5;
                    j9 = j7;
                    function5 = function2;
                    f8 = fK;
                    gdVar2 = gdVarT;
                    eVar3 = eVar2;
                    mVar2 = mVarA;
                    x1Var2 = x1Var;
                    j10 = j6;
                    f9 = f7;
                    function6 = function3;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.t8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.y(vVar, bVar, p0Var, function0, function1, eVar3, gdVar2, f8, z7, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 196608;
            if ((i19 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (mVarA.e(z6, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        gdVarT = T(false, null, mVarA, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = l0.f13562a.k();
                    }
                    if (i17 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = l0.f13562a.h(mVarA, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = l0.f13562a.f(mVarA, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = h2.g(jF, mVarA, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = l0.f13562a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = j2.f13337a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        androidx.compose.ui.e eVar119 = eVar2;
                        i29 = i28;
                        eVar4 = eVar119;
                        x1 x1Var19 = x1VarH;
                        function7 = i.f12745a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var19;
                        i30 = i27 & (-57345);
                    } else {
                        androidx.compose.ui.e eVar1110 = eVar2;
                        i29 = i28;
                        eVar4 = eVar1110;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        gdVarT = T(false, null, mVarA, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = l0.f13562a.k();
                    }
                    if (i17 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = l0.f13562a.h(mVarA, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = l0.f13562a.f(mVarA, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = h2.g(jF, mVarA, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = l0.f13562a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = j2.f13337a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        androidx.compose.ui.e eVar1111 = eVar2;
                        i29 = i28;
                        eVar4 = eVar1111;
                        x1 x1Var110 = x1VarH;
                        function7 = i.f12745a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var110;
                        i30 = i27 & (-57345);
                    } else {
                        androidx.compose.ui.e eVar1112 = eVar2;
                        i29 = i28;
                        eVar4 = eVar1112;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                }
                mVarA.H();
                float f16 = fG;
                if (w.P()) {
                    w.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                }
                a2.Companion companion11 = a2.INSTANCE;
                strB = b2.b(a2.a(wa.m3c_bottom_sheet_pane_title), mVarA, 0);
                androidx.compose.ui.e eVar1113 = eVar4;
                int i317 = i30;
                androidx.compose.ui.e eVarH6 = i3.h(i3.y(vVar.h(eVar4, b2.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                if (z8) {
                    mVarA.s(-1582035383);
                    androidx.compose.ui.e.Companion companion12 = androidx.compose.ui.e.INSTANCE;
                    if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                    }
                    objN5 = mVarA.N();
                    if (z14) {
                        objN5 = bd.f(gdVarT, j1.Vertical, function1);
                        mVarA.G(objN5);
                    } else {
                        objN5 = bd.f(gdVarT, j1.Vertical, function1);
                        mVarA.G(objN5);
                    }
                    eVarB = androidx.compose.ui.input.nestedscroll.a.b(companion12, (s2.a) objN5, null, 2, null);
                    mVarA.q();
                } else {
                    mVarA.s(-1582020872);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarThen6 = eVarH6.then(eVarB);
                x<id> xVarH6 = gdVarT.h();
                j1 j1Var6 = j1.Vertical;
                i31 = (i29 & 3670016) ^ 1572864;
                if (i31 > 1048576) {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } else {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                objN = mVarA.N();
                if (z9) {
                    objN = new Function2() { // from class: i1.q8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function2() { // from class: i1.q8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarE7 = androidx.compose.material3.internal.b.e(eVarThen6, xVarH6, j1Var6, (Function2) objN);
                v0 draggableState7 = gdVarT.h().getDraggableState();
                if (z8) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                boolean z118 = gdVarT.h().z();
                if ((i29 & 57344) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objN2 = mVarA.N();
                if (z11) {
                    objN2 = new j(function1, null);
                    mVarA.G(objN2);
                } else {
                    objN2 = new j(function1, null);
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarI7 = C0305u0.i(eVarE7, draggableState7, j1Var6, z10, null, z118, null, (Function3) objN2, false, 168, null);
                zChanged = mVarA.changed(strB);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.r8
                        public final Object invoke(Object obj) {
                            return C0306f9.w(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.r8
                        public final Object invoke(Object obj) {
                            return C0306f9.w(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                androidx.compose.ui.e eVarD7 = z3.d(u.f(eVarI7, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
                if (i31 <= 1048576) {
                }
                if ((i29 & 112) != 32) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                z13 = z16 | z12;
                objN4 = mVarA.N();
                if (z13) {
                    objN4 = new Function1() { // from class: i1.s8
                        public final Object invoke(Object obj) {
                            return C0306f9.x(gdVarT, bVar, (x0) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.s8
                        public final Object invoke(Object obj) {
                            return C0306f9.x(gdVarT, bVar, (x0) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                gd gdVar9 = gdVarT;
                boolean z119 = z8;
                Function2<? super p008n1.m, ? super Integer, ? extends u3> function110 = function7;
                Function2<? super p008n1.m, ? super Integer, Unit> function111 = function2B;
                int i318 = i317 << 6;
                x1 x1Var111 = x1Var3;
                long j19 = jG;
                gf.c(p0.h(w0.a(eVarD7, (Function1) objN4), gdVarT), x1Var111, j12, j19, f16, 0.0f, null, v.e(728743275, true, new k(function110, bVar, gdVar9, function111, function4, function0, p0Var2, z119), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i318 & 896) | (i318 & 7168) | (57344 & i318), 96);
                if (w.P()) {
                    w.X();
                }
                z7 = z119;
                gdVar2 = gdVar9;
                function5 = function111;
                x1Var2 = x1Var111;
                f9 = f16;
                mVar2 = mVarA;
                f8 = f10;
                function6 = function110;
                j9 = j19;
                eVar3 = eVar1113;
                j10 = j12;
            } else {
                mVarA.n();
                z7 = z5;
                j9 = j7;
                function5 = function2;
                f8 = fK;
                gdVar2 = gdVarT;
                eVar3 = eVar2;
                mVar2 = mVarA;
                x1Var2 = x1Var;
                j10 = j6;
                f9 = f7;
                function6 = function3;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.t8
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.y(vVar, bVar, p0Var, function0, function1, eVar3, gdVar2, f8, z7, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        i11 = 8192;
        if ((i8 & 8) != 0) {
            i9 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (mVarA.P(function1)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i9 |= i12;
        }
        i13 = i8 & 16;
        if (i13 != 0) {
            i9 |= 196608;
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            if ((i6 & 196608) == 0) {
                if (mVarA.changed(eVar2)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i9 |= i14;
            }
        }
        if ((i6 & 1572864) == 0) {
            gdVarT = gdVar;
            if ((i8 & 32) == 0) {
                i33 = 524288;
            } else {
                i33 = 524288;
            }
            i9 |= i33;
        } else {
            gdVarT = gdVar;
        }
        i15 = i8 & 64;
        if (i15 != 0) {
            i9 |= 12582912;
            fK = f6;
        } else {
            fK = f6;
            if ((i6 & 12582912) == 0) {
                if (mVarA.u(fK)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i9 |= i16;
            }
        }
        i17 = i8 & 128;
        if (i17 != 0) {
            i9 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (mVarA.t(z5)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i9 |= i18;
        }
        if ((i6 & 805306368) != 0) {
            i9 |= ((i8 & 256) == 0 || !mVarA.changed(x1Var)) ? 268435456 : 536870912;
        }
        if ((i7 & 6) == 0) {
            if ((i8 & 512) == 0) {
                i19 = i9;
                if (mVarA.x(j6)) {
                }
                i20 = i7 | i34;
            } else {
                i19 = i9;
            }
            i20 = i7 | i34;
        } else {
            i19 = i9;
            i20 = i7;
        }
        if ((i7 & 48) == 0) {
            j8 = j7;
            if ((i8 & 1024) == 0) {
                i32 = 16;
            } else {
                i32 = 16;
            }
            i20 |= i32;
        } else {
            j8 = j7;
        }
        i21 = i20;
        i22 = i8 & 2048;
        if (i22 != 0) {
            i23 = i21 | 384;
        } else if ((i7 & 384) == 0) {
            if (mVarA.u(f7)) {
                i24 = 256;
            } else {
                i24 = 128;
            }
            i23 = i21 | i24;
        } else {
            i23 = i21;
        }
        i25 = i8 & NotificationCompat.FLAG_BUBBLE;
        if (i25 != 0) {
            i27 = i23 | 3072;
        } else {
            i26 = i23;
            if ((i7 & 3072) == 0) {
                i27 = i26 | (mVarA.P(function2) ? 2048 : 1024);
            } else {
                i27 = i26;
            }
        }
        if ((i7 & 24576) != 0) {
            if ((i8 & 8192) == 0) {
                i11 = 16384;
            }
            i27 |= i11;
        }
        if ((i8 & 16384) != 0) {
            if ((i7 & 196608) == 0) {
                i27 |= mVarA.P(function4) ? 131072 : 65536;
            }
            if ((i19 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (mVarA.e(z6, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        gdVarT = T(false, null, mVarA, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = l0.f13562a.k();
                    }
                    if (i17 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = l0.f13562a.h(mVarA, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = l0.f13562a.f(mVarA, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = h2.g(jF, mVarA, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = l0.f13562a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = j2.f13337a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        androidx.compose.ui.e eVar1114 = eVar2;
                        i29 = i28;
                        eVar4 = eVar1114;
                        x1 x1Var112 = x1VarH;
                        function7 = i.f12745a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var112;
                        i30 = i27 & (-57345);
                    } else {
                        androidx.compose.ui.e eVar1115 = eVar2;
                        i29 = i28;
                        eVar4 = eVar1115;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                } else {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        gdVarT = T(false, null, mVarA, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = l0.f13562a.k();
                    }
                    if (i17 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = l0.f13562a.h(mVarA, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = l0.f13562a.f(mVarA, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = h2.g(jF, mVarA, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = l0.f13562a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = j2.f13337a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        androidx.compose.ui.e eVar1116 = eVar2;
                        i29 = i28;
                        eVar4 = eVar1116;
                        x1 x1Var113 = x1VarH;
                        function7 = i.f12745a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var113;
                        i30 = i27 & (-57345);
                    } else {
                        androidx.compose.ui.e eVar1117 = eVar2;
                        i29 = i28;
                        eVar4 = eVar1117;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                }
                mVarA.H();
                float f17 = fG;
                if (w.P()) {
                    w.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                }
                a2.Companion companion13 = a2.INSTANCE;
                strB = b2.b(a2.a(wa.m3c_bottom_sheet_pane_title), mVarA, 0);
                androidx.compose.ui.e eVar1118 = eVar4;
                int i319 = i30;
                androidx.compose.ui.e eVarH7 = i3.h(i3.y(vVar.h(eVar4, b2.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                if (z8) {
                    mVarA.s(-1582035383);
                    androidx.compose.ui.e.Companion companion14 = androidx.compose.ui.e.INSTANCE;
                    if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                    }
                    objN5 = mVarA.N();
                    if (z14) {
                        objN5 = bd.f(gdVarT, j1.Vertical, function1);
                        mVarA.G(objN5);
                    } else {
                        objN5 = bd.f(gdVarT, j1.Vertical, function1);
                        mVarA.G(objN5);
                    }
                    eVarB = androidx.compose.ui.input.nestedscroll.a.b(companion14, (s2.a) objN5, null, 2, null);
                    mVarA.q();
                } else {
                    mVarA.s(-1582020872);
                    mVarA.q();
                    eVarB = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarThen7 = eVarH7.then(eVarB);
                x<id> xVarH7 = gdVarT.h();
                j1 j1Var7 = j1.Vertical;
                i31 = (i29 & 3670016) ^ 1572864;
                if (i31 > 1048576) {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } else {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                objN = mVarA.N();
                if (z9) {
                    objN = new Function2() { // from class: i1.q8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function2() { // from class: i1.q8
                        public final Object invoke(Object obj, Object obj2) {
                            return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarE8 = androidx.compose.material3.internal.b.e(eVarThen7, xVarH7, j1Var7, (Function2) objN);
                v0 draggableState8 = gdVarT.h().getDraggableState();
                if (z8) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                boolean z1110 = gdVarT.h().z();
                if ((i29 & 57344) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objN2 = mVarA.N();
                if (z11) {
                    objN2 = new j(function1, null);
                    mVarA.G(objN2);
                } else {
                    objN2 = new j(function1, null);
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarI8 = C0305u0.i(eVarE8, draggableState8, j1Var7, z10, null, z1110, null, (Function3) objN2, false, 168, null);
                zChanged = mVarA.changed(strB);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.r8
                        public final Object invoke(Object obj) {
                            return C0306f9.w(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.r8
                        public final Object invoke(Object obj) {
                            return C0306f9.w(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                androidx.compose.ui.e eVarD8 = z3.d(u.f(eVarI8, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
                if (i31 <= 1048576) {
                }
                if ((i29 & 112) != 32) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                z13 = z16 | z12;
                objN4 = mVarA.N();
                if (z13) {
                    objN4 = new Function1() { // from class: i1.s8
                        public final Object invoke(Object obj) {
                            return C0306f9.x(gdVarT, bVar, (x0) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.s8
                        public final Object invoke(Object obj) {
                            return C0306f9.x(gdVarT, bVar, (x0) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                gd gdVar10 = gdVarT;
                boolean z1111 = z8;
                Function2<? super p008n1.m, ? super Integer, ? extends u3> function112 = function7;
                Function2<? super p008n1.m, ? super Integer, Unit> function113 = function2B;
                int i3110 = i319 << 6;
                x1 x1Var114 = x1Var3;
                long j110 = jG;
                gf.c(p0.h(w0.a(eVarD8, (Function1) objN4), gdVarT), x1Var114, j12, j110, f17, 0.0f, null, v.e(728743275, true, new k(function112, bVar, gdVar10, function113, function4, function0, p0Var2, z1111), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i3110 & 896) | (i3110 & 7168) | (57344 & i3110), 96);
                if (w.P()) {
                    w.X();
                }
                z7 = z1111;
                gdVar2 = gdVar10;
                function5 = function113;
                x1Var2 = x1Var114;
                f9 = f17;
                mVar2 = mVarA;
                f8 = f10;
                function6 = function112;
                j9 = j110;
                eVar3 = eVar1118;
                j10 = j12;
            } else {
                mVarA.n();
                z7 = z5;
                j9 = j7;
                function5 = function2;
                f8 = fK;
                gdVar2 = gdVarT;
                eVar3 = eVar2;
                mVar2 = mVarA;
                x1Var2 = x1Var;
                j10 = j6;
                f9 = f7;
                function6 = function3;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.t8
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.y(vVar, bVar, p0Var, function0, function1, eVar3, gdVar2, f8, z7, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i27 |= 196608;
        if ((i19 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (mVarA.e(z6, i19 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i8 & 32) != 0) {
                    gdVarT = T(false, null, mVarA, 0, 3);
                    i28 = i19 & (-3670017);
                }
                if (i15 != 0) {
                    i28 = i19;
                    fK = l0.f13562a.k();
                }
                if (i17 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if ((i8 & 256) != 0) {
                    x1VarH = l0.f13562a.h(mVarA, 6);
                    i28 &= -1879048193;
                } else {
                    x1VarH = x1Var;
                }
                if ((i8 & 512) != 0) {
                    i27 &= -15;
                    jF = l0.f13562a.f(mVarA, 6);
                } else {
                    jF = j6;
                }
                if ((i8 & 1024) != 0) {
                    jG = h2.g(jF, mVarA, i27 & 14);
                    i27 &= -113;
                } else {
                    jG = j7;
                }
                if (i22 != 0) {
                    fG = l0.f13562a.g();
                } else {
                    fG = f7;
                }
                if (i25 != 0) {
                    function2B = j2.f13337a.b();
                } else {
                    function2B = function2;
                }
                if ((i8 & 8192) != 0) {
                    androidx.compose.ui.e eVar1119 = eVar2;
                    i29 = i28;
                    eVar4 = eVar1119;
                    x1 x1Var115 = x1VarH;
                    function7 = i.f12745a;
                    f10 = fK;
                    j11 = jF;
                    x1Var3 = x1Var115;
                    i30 = i27 & (-57345);
                } else {
                    androidx.compose.ui.e eVar11110 = eVar2;
                    i29 = i28;
                    eVar4 = eVar11110;
                    f10 = fK;
                    i30 = i27;
                    j11 = jF;
                    x1Var3 = x1VarH;
                    function7 = function3;
                }
            } else {
                if (i13 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i8 & 32) != 0) {
                    gdVarT = T(false, null, mVarA, 0, 3);
                    i28 = i19 & (-3670017);
                }
                if (i15 != 0) {
                    i28 = i19;
                    fK = l0.f13562a.k();
                }
                if (i17 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if ((i8 & 256) != 0) {
                    x1VarH = l0.f13562a.h(mVarA, 6);
                    i28 &= -1879048193;
                } else {
                    x1VarH = x1Var;
                }
                if ((i8 & 512) != 0) {
                    i27 &= -15;
                    jF = l0.f13562a.f(mVarA, 6);
                } else {
                    jF = j6;
                }
                if ((i8 & 1024) != 0) {
                    jG = h2.g(jF, mVarA, i27 & 14);
                    i27 &= -113;
                } else {
                    jG = j7;
                }
                if (i22 != 0) {
                    fG = l0.f13562a.g();
                } else {
                    fG = f7;
                }
                if (i25 != 0) {
                    function2B = j2.f13337a.b();
                } else {
                    function2B = function2;
                }
                if ((i8 & 8192) != 0) {
                    androidx.compose.ui.e eVar11111 = eVar2;
                    i29 = i28;
                    eVar4 = eVar11111;
                    x1 x1Var116 = x1VarH;
                    function7 = i.f12745a;
                    f10 = fK;
                    j11 = jF;
                    x1Var3 = x1Var116;
                    i30 = i27 & (-57345);
                } else {
                    androidx.compose.ui.e eVar11112 = eVar2;
                    i29 = i28;
                    eVar4 = eVar11112;
                    f10 = fK;
                    i30 = i27;
                    j11 = jF;
                    x1Var3 = x1VarH;
                    function7 = function3;
                }
            }
            mVarA.H();
            float f18 = fG;
            if (w.P()) {
                w.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
            }
            a2.Companion companion15 = a2.INSTANCE;
            strB = b2.b(a2.a(wa.m3c_bottom_sheet_pane_title), mVarA, 0);
            androidx.compose.ui.e eVar11113 = eVar4;
            int i3111 = i30;
            androidx.compose.ui.e eVarH8 = i3.h(i3.y(vVar.h(eVar4, b2.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
            if (z8) {
                mVarA.s(-1582035383);
                androidx.compose.ui.e.Companion companion16 = androidx.compose.ui.e.INSTANCE;
                if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                }
                objN5 = mVarA.N();
                if (z14) {
                    objN5 = bd.f(gdVarT, j1.Vertical, function1);
                    mVarA.G(objN5);
                } else {
                    objN5 = bd.f(gdVarT, j1.Vertical, function1);
                    mVarA.G(objN5);
                }
                eVarB = androidx.compose.ui.input.nestedscroll.a.b(companion16, (s2.a) objN5, null, 2, null);
                mVarA.q();
            } else {
                mVarA.s(-1582020872);
                mVarA.q();
                eVarB = androidx.compose.ui.e.INSTANCE;
            }
            androidx.compose.ui.e eVarThen8 = eVarH8.then(eVarB);
            x<id> xVarH8 = gdVarT.h();
            j1 j1Var8 = j1.Vertical;
            i31 = (i29 & 3670016) ^ 1572864;
            if (i31 > 1048576) {
                j12 = j11;
                if ((i29 & 1572864) != 1048576) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } else {
                j12 = j11;
                if ((i29 & 1572864) != 1048576) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            }
            objN = mVarA.N();
            if (z9) {
                objN = new Function2() { // from class: i1.q8
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function2() { // from class: i1.q8
                    public final Object invoke(Object obj, Object obj2) {
                        return C0306f9.u(gdVarT, (r) obj, (b) obj2);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE9 = androidx.compose.material3.internal.b.e(eVarThen8, xVarH8, j1Var8, (Function2) objN);
            v0 draggableState9 = gdVarT.h().getDraggableState();
            if (z8) {
                z10 = false;
            } else {
                z10 = false;
            }
            boolean z1112 = gdVarT.h().z();
            if ((i29 & 57344) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            objN2 = mVarA.N();
            if (z11) {
                objN2 = new j(function1, null);
                mVarA.G(objN2);
            } else {
                objN2 = new j(function1, null);
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarI9 = C0305u0.i(eVarE9, draggableState9, j1Var8, z10, null, z1112, null, (Function3) objN2, false, 168, null);
            zChanged = mVarA.changed(strB);
            objN3 = mVarA.N();
            if (zChanged) {
                objN3 = new Function1() { // from class: i1.r8
                    public final Object invoke(Object obj) {
                        return C0306f9.w(strB, (g0) obj);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function1() { // from class: i1.r8
                    public final Object invoke(Object obj) {
                        return C0306f9.w(strB, (g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarD9 = z3.d(u.f(eVarI9, false, (Function1) objN3, 1, null), x3.b(0, RangesKt.coerceAtLeast((int) gdVarT.l(), 0), 0, 0, 13, null));
            if (i31 <= 1048576) {
            }
            if ((i29 & 112) != 32) {
                z12 = true;
            } else {
                z12 = true;
            }
            z13 = z16 | z12;
            objN4 = mVarA.N();
            if (z13) {
                objN4 = new Function1() { // from class: i1.s8
                    public final Object invoke(Object obj) {
                        return C0306f9.x(gdVarT, bVar, (x0) obj);
                    }
                };
                mVarA.G(objN4);
            } else {
                objN4 = new Function1() { // from class: i1.s8
                    public final Object invoke(Object obj) {
                        return C0306f9.x(gdVarT, bVar, (x0) obj);
                    }
                };
                mVarA.G(objN4);
            }
            gd gdVar11 = gdVarT;
            boolean z1113 = z8;
            Function2<? super p008n1.m, ? super Integer, ? extends u3> function114 = function7;
            Function2<? super p008n1.m, ? super Integer, Unit> function115 = function2B;
            int i3112 = i3111 << 6;
            x1 x1Var117 = x1Var3;
            long j111 = jG;
            gf.c(p0.h(w0.a(eVarD9, (Function1) objN4), gdVarT), x1Var117, j12, j111, f18, 0.0f, null, v.e(728743275, true, new k(function114, bVar, gdVar11, function115, function4, function0, p0Var2, z1113), mVarA, 54), mVarA, ((i29 >> 24) & 112) | 12582912 | (i3112 & 896) | (i3112 & 7168) | (57344 & i3112), 96);
            if (w.P()) {
                w.X();
            }
            z7 = z1113;
            gdVar2 = gdVar11;
            function5 = function115;
            x1Var2 = x1Var117;
            f9 = f18;
            mVar2 = mVarA;
            f8 = f10;
            function6 = function114;
            j9 = j111;
            eVar3 = eVar11113;
            j10 = j12;
        } else {
            mVarA.n();
            z7 = z5;
            j9 = j7;
            function5 = function2;
            f8 = fK;
            gdVar2 = gdVarT;
            eVar3 = eVar2;
            mVar2 = mVarA;
            x1Var2 = x1Var;
            j10 = j6;
            f9 = f7;
            function6 = function3;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.t8
                public final Object invoke(Object obj, Object obj2) {
                    return C0306f9.y(vVar, bVar, p0Var, function0, function1, eVar3, gdVar2, f8, z7, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Pair u(final gd gdVar, final r rVar, x3.b bVar) throws NoWhenBranchMatchedException {
        id idVar;
        final float fK = x3.b.k(bVar.getValue());
        e1 e1VarA = androidx.compose.material3.internal.b.a(new Function1() { // from class: i1.u8
            public final Object invoke(Object obj) {
                return C0306f9.v(fK, rVar, gdVar, (f1) obj);
            }
        });
        int i6 = m.f12775a[gdVar.h().y().ordinal()];
        if (i6 == 1) {
            idVar = id.Hidden;
        } else if (i6 == 2) {
            idVar = id.PartiallyExpanded;
            if (!e1VarA.d(idVar)) {
                idVar = id.Expanded;
                if (!e1VarA.d(idVar)) {
                    idVar = id.Hidden;
                }
            }
        } else {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            idVar = id.Expanded;
            if (!e1VarA.d(idVar)) {
                idVar = id.Hidden;
            }
        }
        return TuplesKt.to(e1VarA, idVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(float f6, r rVar, gd gdVar, f1 f1Var) {
        f1Var.a(id.Hidden, f6);
        if (((int) (rVar.getPackedValue() & 4294967295L)) > f6 / 2 && !gdVar.getSkipPartiallyExpanded()) {
            f1Var.a(id.PartiallyExpanded, f6 / 2.0f);
        }
        if (((int) (rVar.getPackedValue() & 4294967295L)) != 0) {
            f1Var.a(id.Expanded, Math.max(0.0f, f6 - ((int) (rVar.getPackedValue() & 4294967295L))));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(String str, g0 g0Var) {
        d0.m0(g0Var, str);
        d0.G0(g0Var, 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(gd gdVar, a0.b bVar, x0 x0Var) {
        float fX = gdVar.h().x();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x0Var.getSize() & 4294967295L));
        if (!Float.isNaN(fX) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
            float fFloatValue = ((Number) bVar.n()).floatValue();
            x0Var.z(R(x0Var, fFloatValue));
            x0Var.D(S(x0Var, fFloatValue));
            x0Var.e0(g2.a(0.5f, (fX + fIntBitsToFloat) / fIntBitsToFloat));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.foundation.layout.v vVar, a0.b bVar, p0 p0Var, Function0 function0, Function1 function1, androidx.compose.ui.e eVar, gd gdVar, float f6, boolean z5, x1 x1Var, long j6, long j7, float f7, Function2 function2, Function2 function3, Function3 function4, int i6, int i7, int i8, p008n1.m mVar, int i9) {
        t(vVar, bVar, p0Var, function0, function1, eVar, gdVar, f6, z5, x1Var, j6, j7, f7, function2, function3, function4, mVar, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(gd gdVar, h0 h0Var, h0 h0Var2, h0 h0Var3) {
        gdVar.u(h0Var);
        gdVar.t(h0Var2);
        gdVar.s(h0Var3);
        return Unit.INSTANCE;
    }
}
