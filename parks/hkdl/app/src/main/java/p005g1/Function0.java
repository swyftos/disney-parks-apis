package p005g1;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.v3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.foundation.layout.y3;
import androidx.compose.foundation.w;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.baidu.location.LocationConst;
import e2.e;
import g2.f;
import h1.a2;
import h1.b2;
import h1.e1;
import h1.f1;
import h1.x;
import j1.a0;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p002c0.C0334u0;
import p002c0.d2;
import p002c0.j1;
import p002c0.v0;
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p008k1.c0;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import p008k1.q3;
import q2.j0;
import q2.t0;
import u3.b;
import u3.r;
import z.h0;
import z.o;

/* JADX INFO: renamed from: g1.a9, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¼\u0001\u0010\u001b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\r2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aë\u0001\u0010)\u001a\u00020\u0001*\u00020\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00002\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0019H\u0001¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010-\u001a\u00020\u001f*\u00020+2\u0006\u0010,\u001a\u00020\u001fH\u0002¢\u0006\u0004\b-\u0010.\u001a\u001b\u0010/\u001a\u00020\u001f*\u00020+2\u0006\u0010,\u001a\u00020\u001fH\u0002¢\u0006\u0004\b/\u0010.\u001a/\u00103\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\t2\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\t0\u0017H\u0007¢\u0006\u0004\b3\u00104\u001a5\u00108\u001a\u00020\u00012\u0006\u00105\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0003¢\u0006\u0004\b8\u00109\"\u0014\u0010<\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;\"\u0014\u0010>\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;\"\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D²\u0006\f\u0010C\u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/Modifier;", "modifier", "Lg1/mc;", "sheetState", "Lu3/h;", "sheetMaxWidth", "", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "tonalElevation", "scrimColor", "dragHandle", "Landroidx/compose/foundation/layout/s3;", "contentWindowInsets", "Lg1/j9;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e0;", "Lkotlin/ExtensionFunctionType;", "content", "s", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lg1/mc;FZLandroidx/compose/ui/graphics/x1;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lg1/j9;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/foundation/layout/u;", "Lz/b;", "", "Lz/o;", "predictiveBackProgress", "Lkotlinx/coroutines/p0;", "scope", "animateToDismiss", "Lkotlin/ParameterName;", "name", "velocity", "settleToDismiss", "t", "(Landroidx/compose/foundation/layout/u;Lz/b;Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lg1/mc;FZLandroidx/compose/ui/graphics/x1;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/graphics/x0;", "progress", "R", "(Landroidx/compose/ui/graphics/x0;F)F", "S", "skipPartiallyExpanded", "Lg1/oc;", "confirmValueChange", "T", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lg1/mc;", "color", "visible", "dismissEnabled", "H", "(JLkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/Composer;I)V", "a", "F", "PredictiveBackMaxScaleXDistance", "b", "PredictiveBackMaxScaleYDistance", "Landroidx/compose/ui/graphics/f2;", "c", "J", "PredictiveBackChildTransformOrigin", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,557:1\n113#2:558\n113#2:609\n113#2:683\n113#2:684\n1282#3,6:559\n1282#3,3:572\n1285#3,3:576\n1282#3,6:579\n1282#3,6:585\n1282#3,6:591\n1282#3,6:597\n1282#3,6:603\n1282#3,6:611\n1282#3,6:617\n1282#3,6:623\n1282#3,6:629\n1282#3,6:635\n1282#3,6:647\n1282#3,6:655\n1282#3,6:661\n1282#3,6:667\n607#4:565\n604#4,6:566\n605#5:575\n186#6:610\n264#6:654\n57#7:641\n61#7:644\n61#7:679\n60#8:642\n70#8:645\n90#8:674\n90#8:676\n90#8:678\n70#8:680\n22#9:643\n22#9:646\n22#9:681\n635#10:653\n59#11:673\n59#11:675\n59#11:677\n85#12:682\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n*L\n132#1:558\n231#1:609\n554#1:683\n555#1:684\n145#1:559,6\n150#1:572,3\n150#1:576,3\n151#1:579,6\n162#1:585,6\n168#1:591,6\n173#1:597,6\n213#1:603,6\n285#1:611,6\n295#1:617,6\n332#1:623,6\n334#1:629,6\n339#1:635,6\n501#1:647,6\n526#1:655,6\n527#1:661,6\n538#1:667,6\n150#1:565\n150#1:566,6\n150#1:575\n274#1:610\n523#1:654\n439#1:641\n448#1:644\n341#1:679\n439#1:642\n448#1:645\n302#1:674\n306#1:676\n307#1:678\n341#1:680\n439#1:643\n448#1:646\n341#1:681\n517#1:653\n302#1:673\n306#1:675\n307#1:677\n519#1:682\n*E\n"})
public final class Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f12638a = u3.h.h(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f12639b = u3.h.h(24);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f12640c = g2.a(0.5f, 0.0f);

    /* JADX INFO: renamed from: g1.a9$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, s3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f12641a = new a();

        a() {
        }

        public final s3 a(Composer composer, int i6) {
            composer.v(-511854661);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-511854661, i6, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:134)");
            }
            s3 s3VarM = n0.f14093a.m(composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return s3VarM;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: g1.a9$b */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$1", f = "ModalBottomSheet.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12642j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z.b<Float, o> f12643k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z.b<Float, o> bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f12643k = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f12643k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12642j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b<Float, o> bVar = this.f12643k;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                this.f12642j = 1;
                if (z.b.f(bVar, fBoxFloat, null, null, null, this, 14, null) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: g1.a9$c */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$2", f = "ModalBottomSheet.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12644j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ mc f12645k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(mc mcVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f12645k = mcVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f12645k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12644j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                mc mcVar = this.f12645k;
                this.f12644j = 1;
                if (mcVar.q(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: g1.a9$d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$3", f = "ModalBottomSheet.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12646j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ mc f12647k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(mc mcVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f12647k = mcVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f12647k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12646j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                mc mcVar = this.f12647k;
                this.f12646j = 1;
                if (mcVar.o(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: g1.a9$e */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheet$4\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,557:1\n1282#2,6:558\n70#3:564\n67#3,9:565\n77#3:604\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n347#5,9:580\n356#5,3:600\n4206#6,6:592\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheet$4\n*L\n186#1:558,6\n186#1:564\n186#1:565,9\n186#1:604\n186#1:574,6\n186#1:589,3\n186#1:598,2\n186#1:603\n186#1:580,9\n186#1:600,3\n186#1:592,6\n*E\n"})
    static final class e implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f12648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f12649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ mc f12650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j9 f12651d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z.b<Float, o> f12652e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f12653f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f12654g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Modifier f12655h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f12656i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f12657j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ x1 f12658k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f12659l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f12660m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ float f12661n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f12662o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, s3> f12663p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f12664q;

        /* JADX WARN: Multi-variable type inference failed */
        e(long j6, kotlin.jvm.functions.Function0<Unit> function0, mc mcVar, j9 j9Var, z.b<Float, o> bVar, p0 p0Var, Function1<? super Float, Unit> function1, Modifier modifier, float f6, boolean z6, x1 x1Var, long j7, long j8, float f7, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, ? extends s3> function3, Function3<? super e0, ? super Composer, ? super Integer, Unit> function4) {
            this.f12648a = j6;
            this.f12649b = function0;
            this.f12650c = mcVar;
            this.f12651d = j9Var;
            this.f12652e = bVar;
            this.f12653f = p0Var;
            this.f12654g = function1;
            this.f12655h = modifier;
            this.f12656i = f6;
            this.f12657j = z6;
            this.f12658k = x1Var;
            this.f12659l = j7;
            this.f12660m = j8;
            this.f12661n = f7;
            this.f12662o = function2;
            this.f12663p = function3;
            this.f12664q = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(f0 f0Var) {
            d0.B0(f0Var, true);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1010026864, i6, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:185)");
            }
            Modifier modifierA = y3.a(g3.f(Modifier.INSTANCE, 0.0f, 1, null));
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.b9
                    public final Object invoke(Object obj) {
                        return Function0.e.c((f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierF = u.f(modifierA, false, (Function1) objO, 1, null);
            long j6 = this.f12648a;
            kotlin.jvm.functions.Function0<Unit> function0 = this.f12649b;
            mc mcVar = this.f12650c;
            j9 j9Var = this.f12651d;
            z.b<Float, o> bVar = this.f12652e;
            p0 p0Var = this.f12653f;
            Function1<Float, Unit> function1 = this.f12654g;
            Modifier modifier = this.f12655h;
            float f6 = this.f12656i;
            boolean z6 = this.f12657j;
            x1 x1Var = this.f12658k;
            long j7 = this.f12659l;
            long j8 = this.f12660m;
            float f7 = this.f12661n;
            Function2<Composer, Integer, Unit> function2 = this.f12662o;
            Function2<Composer, Integer, s3> function3 = this.f12663p;
            Function3<e0, Composer, Integer, Unit> function4 = this.f12664q;
            u2.d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
            w2.g.Companion companion = w2.g.INSTANCE;
            kotlin.jvm.functions.Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            v vVar = v.f3649a;
            Function0.H(j6, function0, mcVar.n() != oc.Hidden, j9Var.getShouldDismissOnClickOutside(), composer, 0);
            Function0.t(vVar, bVar, p0Var, function0, function1, modifier, mcVar, f6, z6, x1Var, j7, j8, f7, function2, function3, function4, composer, (z.b.f24050m << 3) | 6, 0, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: g1.a9$f */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5$1", f = "ModalBottomSheet.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12665j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ mc f12666k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(mc mcVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f12666k = mcVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f12666k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12665j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                mc mcVar = this.f12666k;
                this.f12665j = 1;
                if (mcVar.w(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: g1.a9$g */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12667j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ mc f12668k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(mc mcVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f12668k = mcVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f12668k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12667j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                mc mcVar = this.f12668k;
                this.f12667j = 1;
                if (mcVar.o(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: g1.a9$h */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12669j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ mc f12670k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f12671l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(mc mcVar, float f6, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f12670k = mcVar;
            this.f12671l = f6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f12670k, this.f12671l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12669j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                mc mcVar = this.f12670k;
                float f6 = this.f12671l;
                this.f12669j = 1;
                if (mcVar.v(f6, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: g1.a9$i */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i implements Function2<Composer, Integer, s3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f12672a = new i();

        i() {
        }

        public final s3 a(Composer composer, int i6) {
            composer.v(1023699493);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1023699493, i6, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:270)");
            }
            s3 s3VarM = n0.f14093a.m(composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return s3VarM;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: g1.a9$j */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", f = "ModalBottomSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12673j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ float f12674k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f12675l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(Function1<? super Float, Unit> function1, Continuation<? super j> continuation) {
            super(3, continuation);
            this.f12675l = function1;
        }

        public final Object a(p0 p0Var, float f6, Continuation<? super Unit> continuation) {
            j jVar = new j(this.f12675l, continuation);
            jVar.f12674k = f6;
            return jVar.invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((p0) obj, ((Number) obj2).floatValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f12673j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f12675l.invoke(Boxing.boxFloat(this.f12674k));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: g1.a9$k */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,557:1\n1282#2,6:558\n87#3:564\n84#3,9:565\n94#3:607\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:606\n347#5,9:580\n356#5:600\n357#5,2:604\n4206#6,6:592\n192#7:601\n195#7:602\n198#7:603\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7\n*L\n363#1:558,6\n360#1:564\n360#1:565,9\n360#1:607\n360#1:574,6\n360#1:589,3\n360#1:598,2\n360#1:606\n360#1:580,9\n360#1:600\n360#1:604,2\n360#1:592,6\n380#1:601\n381#1:602\n382#1:603\n*E\n"})
    static final class k implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, s3> f12676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z.b<Float, o> f12677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ mc f12678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f12679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f12680e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f12681f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p0 f12682g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f12683h;

        /* JADX INFO: renamed from: g1.a9$k$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7$2$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,557:1\n1282#2,6:558\n1282#2,6:564\n70#3:570\n67#3,9:571\n77#3:610\n79#4,6:580\n86#4,3:595\n89#4,2:604\n93#4:609\n347#5,9:586\n356#5,3:606\n4206#6,6:598\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7$2$1\n*L\n386#1:558,6\n393#1:564,6\n384#1:570\n384#1:571,9\n384#1:610\n384#1:580,6\n384#1:595,3\n384#1:604,2\n384#1:609\n384#1:586,9\n384#1:606,3\n384#1:598,6\n*E\n"})
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ mc f12684a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f12685b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p0 f12686c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f12687d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f12688e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f12689f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f12690g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f12691h;

            /* JADX INFO: renamed from: g1.a9$k$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {389}, m = "invokeSuspend", n = {}, s = {})
            static final class C0184a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f12692j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ mc f12693k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0184a(mc mcVar, Continuation<? super C0184a> continuation) {
                    super(2, continuation);
                    this.f12693k = mcVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0184a(this.f12693k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f12692j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        mc mcVar = this.f12693k;
                        this.f12692j = 1;
                        if (mcVar.g(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: g1.a9$k$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2", f = "ModalBottomSheet.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f12694j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ mc f12695k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(mc mcVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f12695k = mcVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f12695k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f12694j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        mc mcVar = this.f12695k;
                        this.f12694j = 1;
                        if (mcVar.w(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: g1.a9$k$a$c */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$2$1$1$2$1", f = "ModalBottomSheet.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
            static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f12696j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ mc f12697k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(mc mcVar, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f12697k = mcVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f12697k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f12696j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        mc mcVar = this.f12697k;
                        this.f12696j = 1;
                        if (mcVar.g(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: g1.a9$k$a$d */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$2$1$1$3$1", f = "ModalBottomSheet.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
            static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f12698j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ mc f12699k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(mc mcVar, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f12699k = mcVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f12699k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f12698j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        mc mcVar = this.f12699k;
                        this.f12698j = 1;
                        if (mcVar.q(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: g1.a9$k$a$e */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public /* synthetic */ class e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f12700a;

                static {
                    int[] iArr = new int[oc.values().length];
                    try {
                        iArr[oc.Expanded.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[oc.PartiallyExpanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f12700a = iArr;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(mc mcVar, kotlin.jvm.functions.Function0<Unit> function0, p0 p0Var, boolean z6, String str, String str2, String str3, Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f12684a = mcVar;
                this.f12685b = function0;
                this.f12686c = p0Var;
                this.f12687d = z6;
                this.f12688e = str;
                this.f12689f = str2;
                this.f12690g = str3;
                this.f12691h = function2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit g(mc mcVar, kotlin.jvm.functions.Function0 function0, p0 p0Var) {
                int i6 = e.f12700a[mcVar.i().ordinal()];
                if (i6 == 1) {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                } else if (i6 != 2) {
                    kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(mcVar, null), 3, (Object) null);
                } else {
                    kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0184a(mcVar, null), 3, (Object) null);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit h(boolean z6, final mc mcVar, String str, String str2, String str3, final kotlin.jvm.functions.Function0 function0, final p0 p0Var, f0 f0Var) {
                if (z6) {
                    d0.k(f0Var, str, new kotlin.jvm.functions.Function0() { // from class: g1.f9
                        public final Object invoke() {
                            return Boolean.valueOf(Function0.k.a.i(function0));
                        }
                    });
                    if (mcVar.i() == oc.PartiallyExpanded) {
                        d0.n(f0Var, str2, new kotlin.jvm.functions.Function0() { // from class: g1.g9
                            public final Object invoke() {
                                return Boolean.valueOf(Function0.k.a.j(mcVar, p0Var, mcVar));
                            }
                        });
                    } else if (mcVar.k()) {
                        d0.d(f0Var, str3, new kotlin.jvm.functions.Function0() { // from class: g1.h9
                            public final Object invoke() {
                                return Boolean.valueOf(Function0.k.a.k(mcVar, p0Var));
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean i(kotlin.jvm.functions.Function0 function0) {
                function0.invoke();
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean j(mc mcVar, p0 p0Var, mc mcVar2) {
                if (!((Boolean) mcVar.h().s().invoke(oc.Expanded)).booleanValue()) {
                    return true;
                }
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(mcVar2, null), 3, (Object) null);
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean k(mc mcVar, p0 p0Var) {
                if (!((Boolean) mcVar.h().s().invoke(oc.PartiallyExpanded)).booleanValue()) {
                    return true;
                }
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(mcVar, null), 3, (Object) null);
                return true;
            }

            public final void f(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2000500644, i6, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.kt:383)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean zChanged = composer.changed(this.f12684a) | composer.changed(this.f12685b) | composer.R(this.f12686c);
                final mc mcVar = this.f12684a;
                final kotlin.jvm.functions.Function0<Unit> function0 = this.f12685b;
                final p0 p0Var = this.f12686c;
                Object objO = composer.O();
                if (zChanged || objO == Composer.INSTANCE.a()) {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.d9
                        public final Object invoke() {
                            return Function0.k.a.g(mcVar, function0, p0Var);
                        }
                    };
                    composer.I(objO);
                }
                Modifier modifierH = z.h(companion, false, null, null, (kotlin.jvm.functions.Function0) objO, 7, null);
                boolean zW = composer.w(this.f12687d) | composer.changed(this.f12684a) | composer.changed(this.f12688e) | composer.changed(this.f12685b) | composer.changed(this.f12689f) | composer.R(this.f12686c) | composer.changed(this.f12690g);
                final boolean z6 = this.f12687d;
                final mc mcVar2 = this.f12684a;
                final String str = this.f12688e;
                final String str2 = this.f12689f;
                final String str3 = this.f12690g;
                final kotlin.jvm.functions.Function0<Unit> function1 = this.f12685b;
                final p0 p0Var2 = this.f12686c;
                Object objO2 = composer.O();
                if (zW || objO2 == Composer.INSTANCE.a()) {
                    Function1 function2 = new Function1() { // from class: g1.e9
                        public final Object invoke(Object obj) {
                            return Function0.k.a.h(z6, mcVar2, str, str2, str3, function1, p0Var2, (f0) obj);
                        }
                    };
                    composer.I(function2);
                    objO2 = function2;
                }
                Modifier modifierE = u.e(modifierH, true, (Function1) objO2);
                Function2<Composer, Integer, Unit> function3 = this.f12691h;
                u2.d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
                int iA = p008k1.g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composer, modifierE);
                w2.g.Companion companion2 = w2.g.INSTANCE;
                kotlin.jvm.functions.Function0<w2.g> function0A = companion2.a();
                if (composer.E() == null) {
                    p008k1.g.d();
                }
                composer.n();
                if (composer.getInserting()) {
                    composer.V(function0A);
                } else {
                    composer.j();
                }
                Composer composerA = q3.a(composer);
                q3.b(composerA, d0VarI, companion2.e());
                q3.b(composerA, c0VarI, companion2.g());
                Function2<w2.g, Integer, Unit> function2B = companion2.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE2, companion2.f());
                v vVar = v.f3649a;
                function3.invoke(composer, 0);
                composer.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                f((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        k(Function2<? super Composer, ? super Integer, ? extends s3> function2, z.b<Float, o> bVar, mc mcVar, Function2<? super Composer, ? super Integer, Unit> function3, Function3<? super e0, ? super Composer, ? super Integer, Unit> function4, kotlin.jvm.functions.Function0<Unit> function0, p0 p0Var, boolean z6) {
            this.f12676a = function2;
            this.f12677b = bVar;
            this.f12678c = mcVar;
            this.f12679d = function3;
            this.f12680e = function4;
            this.f12681f = function0;
            this.f12682g = p0Var;
            this.f12683h = z6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(z.b bVar, x0 x0Var) {
            float fFloatValue = ((Number) bVar.m()).floatValue();
            float fR = Function0.R(x0Var, fFloatValue);
            float fS = Function0.S(x0Var, fFloatValue);
            x0Var.E(fS == 0.0f ? 1.0f : fR / fS);
            x0Var.c0(Function0.f12640c);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(728743275, i6, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:359)");
            }
            Modifier modifierG = x3.g(g3.h(Modifier.INSTANCE, 0.0f, 1, null), (s3) this.f12676a.invoke(composer, 0));
            boolean zR = composer.R(this.f12677b);
            final z.b<Float, o> bVar = this.f12677b;
            Object objO = composer.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.c9
                    public final Object invoke(Object obj) {
                        return Function0.k.c(bVar, (x0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierC = q0.c(w0.a(modifierG, (Function1) objO), this.f12678c);
            Function2<Composer, Integer, Unit> function2 = this.f12679d;
            Function3<e0, Composer, Integer, Unit> function3 = this.f12680e;
            mc mcVar = this.f12678c;
            kotlin.jvm.functions.Function0<Unit> function0 = this.f12681f;
            p0 p0Var = this.f12682g;
            boolean z6 = this.f12683h;
            u2.d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.k(), composer, 0);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierC);
            w2.g.Companion companion = w2.g.INSTANCE;
            kotlin.jvm.functions.Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.f3379a;
            if (function2 != null) {
                composer.v(1352934765);
                a2.Companion companion2 = a2.INSTANCE;
                hc.g(f0Var, s1.v.e(2000500644, true, new a(mcVar, function0, p0Var, z6, b2.b(a2.a(ra.f14688b), composer, 0), b2.b(a2.a(ra.f14690d), composer, 0), b2.b(a2.a(ra.f14687a), composer, 0), function2), composer, 54), composer, 54);
                composer.t();
            } else {
                composer.v(1356009965);
                composer.t();
            }
            function3.invoke(f0Var, composer, 6);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: g1.a9$l */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f12701a;

        l(kotlin.jvm.functions.Function0<Unit> function0) {
            this.f12701a = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(kotlin.jvm.functions.Function0 function0, e2.e eVar) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final kotlin.jvm.functions.Function0<Unit> function0 = this.f12701a;
            Object objK = d2.k(j0Var, null, null, null, new Function1() { // from class: g1.i9
                public final Object invoke(Object obj) {
                    return Function0.l.b(function0, (e) obj);
                }
            }, continuation, 7, null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: g1.a9$m */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12702a;

        static {
            int[] iArr = new int[oc.values().length];
            try {
                iArr[oc.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[oc.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[oc.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12702a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(mc mcVar, p0 p0Var, z.b bVar, final kotlin.jvm.functions.Function0 function0) {
        if (mcVar.i() == oc.Expanded && mcVar.k()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(bVar, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(mcVar, null), 3, (Object) null);
        } else {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(mcVar, null), 3, (Object) null).invokeOnCompletion(new Function1() { // from class: g1.x8
                public final Object invoke(Object obj) {
                    return Function0.B(function0, (Throwable) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(kotlin.jvm.functions.Function0 function0, Throwable th) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(kotlin.jvm.functions.Function0 function0, Modifier modifier, mc mcVar, float f6, boolean z6, x1 x1Var, long j6, long j7, float f7, long j8, Function2 function2, Function2 function3, j9 j9Var, Function3 function4, int i6, int i7, int i8, Composer composer, int i9) {
        s(function0, modifier, mcVar, f6, z6, x1Var, j6, j7, f7, j8, function2, function3, j9Var, function4, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(final mc mcVar, p0 p0Var, final kotlin.jvm.functions.Function0 function0) {
        if (((Boolean) mcVar.h().s().invoke(oc.Hidden)).booleanValue()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new g(mcVar, null), 3, (Object) null).invokeOnCompletion(new Function1() { // from class: g1.w8
                public final Object invoke(Object obj) {
                    return Function0.E(mcVar, function0, (Throwable) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(mc mcVar, kotlin.jvm.functions.Function0 function0, Throwable th) {
        if (!mcVar.p()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(p0 p0Var, final mc mcVar, final kotlin.jvm.functions.Function0 function0, float f6) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new h(mcVar, f6, null), 3, (Object) null).invokeOnCompletion(new Function1() { // from class: g1.y8
            public final Object invoke(Object obj) {
                return Function0.G(mcVar, function0, (Throwable) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(mc mcVar, kotlin.jvm.functions.Function0 function0, Throwable th) {
        if (!mcVar.p()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(final long j6, final kotlin.jvm.functions.Function0<Unit> function0, final boolean z6, final boolean z7, Composer composer, final int i6) {
        int i7;
        int i8;
        Modifier modifierE;
        Composer composerD = composer.D(-391613911);
        if ((i6 & 6) == 0) {
            i7 = (composerD.A(j6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.w(z6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.w(z7) ? 2048 : 1024;
        }
        if (composerD.g((i7 & 1171) != 1170, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-391613911, i7, -1, "androidx.compose.material3.Scrim (ModalBottomSheet.kt:514)");
            }
            if (j6 != 16) {
                composerD.v(-1438582326);
                int i9 = i7;
                final n3<Float> n3VarE = z.e.e(z6 ? 1.0f : 0.0f, n9.b(a0.DefaultEffects, composerD, 6), 0.0f, null, null, composerD, 0, 28);
                a2.Companion companion = a2.INSTANCE;
                final String strB = b2.b(a2.a(y1.m.f23799b), composerD, 0);
                if (z7) {
                    composerD.v(-1438283579);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    int i10 = i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    boolean z8 = i10 == 32;
                    Object objO = composerD.O();
                    if (z8 || objO == Composer.INSTANCE.a()) {
                        objO = new l(function0);
                        composerD.I(objO);
                    }
                    Modifier modifierC = t0.c(companion2, function0, (PointerInputEventHandler) objO);
                    boolean zChanged = (i10 == 32) | composerD.changed(strB);
                    Object objO2 = composerD.O();
                    if (zChanged || objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function1() { // from class: g1.z8
                            public final Object invoke(Object obj) {
                                return Function0.J(strB, function0, (f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    i8 = 1;
                    modifierE = u.e(modifierC, true, (Function1) objO2);
                    composerD.t();
                } else {
                    i8 = 1;
                    composerD.v(-1437857391);
                    composerD.t();
                    modifierE = Modifier.INSTANCE;
                }
                Modifier modifierThen = g3.f(Modifier.INSTANCE, 0.0f, i8, null).then(modifierE);
                int i11 = (composerD.changed(n3VarE) ? 1 : 0) | ((i9 & 14) == 4 ? i8 : 0);
                Object objO3 = composerD.O();
                if (i11 != 0 || objO3 == Composer.INSTANCE.a()) {
                    objO3 = new Function1() { // from class: g1.j8
                        public final Object invoke(Object obj) {
                            return Function0.L(j6, n3VarE, (f) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                w.b(modifierThen, (Function1) objO3, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-1437676103);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.k8
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.M(j6, function0, z6, z7, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float I(n3<Float> n3Var) {
        return n3Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(String str, final kotlin.jvm.functions.Function0 function0, f0 f0Var) {
        d0.C0(f0Var, 1.0f);
        d0.d0(f0Var, str);
        d0.A(f0Var, null, new kotlin.jvm.functions.Function0() { // from class: g1.q8
            public final Object invoke() {
                return Boolean.valueOf(Function0.K(function0));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(kotlin.jvm.functions.Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(long j6, n3 n3Var, g2.f fVar) {
        g2.f.L1(fVar, j6, 0L, 0L, RangesKt.coerceIn(I(n3Var), 0.0f, 1.0f), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(long j6, kotlin.jvm.functions.Function0 function0, boolean z6, boolean z7, int i6, Composer composer, int i7) {
        H(j6, function0, z6, z7, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R(x0 x0Var, float f6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x0Var.getSize() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (w3.c.b(0.0f, Math.min(x0Var.V1(f12638a), fIntBitsToFloat), f6) / fIntBitsToFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float S(x0 x0Var, float f6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x0Var.getSize() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (w3.c.b(0.0f, Math.min(x0Var.V1(f12639b), fIntBitsToFloat), f6) / fIntBitsToFloat);
    }

    public static final mc T(boolean z6, Function1<? super oc, Boolean> function1, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        boolean z7 = z6;
        if ((i7 & 2) != 0) {
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.i8
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(Function0.U((oc) obj));
                    }
                };
                composer.I(objO);
            }
            function1 = (Function1) objO;
        }
        Function1<? super oc, Boolean> function2 = function1;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-778250030, i6, -1, "androidx.compose.material3.rememberModalBottomSheetState (ModalBottomSheet.kt:502)");
        }
        mc mcVarK = hc.k(z7, function2, oc.Hidden, false, 0.0f, 0.0f, composer, (i6 & 14) | 384 | (i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 56);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return mcVarK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U(oc ocVar) {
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
    public static final void s(final kotlin.jvm.functions.Function0<Unit> function0, Modifier modifier, mc mcVar, float f6, boolean z6, x1 x1Var, long j6, long j7, float f7, long j8, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, ? extends s3> function3, j9 j9Var, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        Modifier modifier2;
        final mc mcVarT;
        int i10;
        float f8;
        int i11;
        int i12;
        boolean z7;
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
        boolean z8;
        Composer composer2;
        final long j9;
        final Function2<? super Composer, ? super Integer, ? extends s3> function5;
        final j9 j9Var2;
        final float f9;
        final boolean z9;
        final Modifier modifier3;
        final mc mcVar2;
        final x1 x1Var2;
        final long j10;
        final float f10;
        final long j11;
        final Function2<? super Composer, ? super Integer, Unit> function6;
        d3 d3VarF;
        float fK;
        long jF;
        long jG;
        float fH;
        long j12;
        Function2<? super Composer, ? super Integer, Unit> function2A;
        Function2<? super Composer, ? super Integer, ? extends s3> function7;
        int i25;
        float f11;
        j9 j9Var3;
        float f12;
        Function2<? super Composer, ? super Integer, ? extends s3> function8;
        long j13;
        boolean z10;
        Modifier modifier4;
        x1 x1Var3;
        Function2<? super Composer, ? super Integer, Unit> function9;
        long j14;
        long j15;
        final h0 h0VarB;
        final h0 h0VarB2;
        final h0 h0VarB3;
        int i26;
        boolean zR;
        Object objO;
        Object objO2;
        Composer.Companion companion;
        final p0 p0Var;
        int i27;
        boolean z11;
        boolean z12;
        Object objO3;
        boolean z13;
        boolean z14;
        Object objO4;
        Object objO5;
        final z.b bVar;
        boolean z15;
        boolean z16;
        Object objO6;
        boolean z17;
        Object objO7;
        int i28;
        int i29;
        int i30;
        int i31;
        Composer composerD = composer.D(1904798512);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        int i32 = i8 & 2;
        if (i32 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i9 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i8 & 4) == 0) {
                    mcVarT = mcVar;
                    int i33 = composerD.changed(mcVarT) ? 256 : 128;
                    i9 |= i33;
                } else {
                    mcVarT = mcVar;
                }
                i9 |= i33;
            } else {
                mcVarT = mcVar;
            }
            i10 = i8 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    f8 = f6;
                    if (composerD.x(f8)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i9 |= i11;
                }
                i12 = i8 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i9 |= i13;
                    }
                    if ((i6 & 196608) == 0) {
                        x1VarH = x1Var;
                        if ((i8 & 32) == 0 || !composerD.changed(x1VarH)) {
                            i31 = 65536;
                        } else {
                            i31 = 131072;
                        }
                        i9 |= i31;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i8 & 64) == 0 || !composerD.A(j6)) {
                            i30 = 524288;
                        } else {
                            i30 = 1048576;
                        }
                        i9 |= i30;
                    }
                    if ((i6 & 12582912) == 0) {
                        int i34 = i9;
                        if ((i8 & 128) == 0 || !composerD.A(j7)) {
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
                        if (composerD.x(f7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i14 |= i16;
                    }
                    if ((i6 & 805306368) != 0) {
                        if ((i8 & 512) == 0 || !composerD.A(j8)) {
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
                        if (composerD.R(function2)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i7 & 48) != 0) {
                        i18 |= ((i8 & 2048) == 0 || !composerD.R(function3)) ? 16 : 32;
                    }
                    i20 = i18;
                    i21 = i8 & 4096;
                    if (i21 != 0) {
                        i23 = i20 | 384;
                    } else {
                        i22 = i20;
                        if ((i7 & 384) != 0) {
                            if (composerD.changed(j9Var)) {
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
                            i23 |= composerD.R(function4) ? 2048 : 1024;
                        }
                        if ((i14 & 306783379) == 306783378 || (i23 & 1171) != 1170) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i14 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i32 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if ((i8 & 4) != 0) {
                                    i14 &= -897;
                                    mcVarT = T(false, null, composerD, 0, 3);
                                }
                                if (i10 != 0) {
                                    fK = n0.f14093a.k();
                                } else {
                                    fK = f8;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    i14 &= -458753;
                                    x1VarH = n0.f14093a.h(composerD, 6);
                                }
                                if ((i8 & 64) != 0) {
                                    jF = n0.f14093a.f(composerD, 6);
                                    i14 &= -3670017;
                                } else {
                                    jF = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                    i14 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if (i15 != 0) {
                                    fH = u3.h.h(0);
                                } else {
                                    fH = f7;
                                }
                                if ((i8 & 512) != 0) {
                                    j12 = n0.f14093a.j(composerD, 6);
                                    i14 &= -1879048193;
                                } else {
                                    j12 = j8;
                                }
                                if (i17 != 0) {
                                    function2A = f2.f13201a.a();
                                } else {
                                    function2A = function2;
                                }
                                if ((i8 & 2048) != 0) {
                                    function7 = a.f12641a;
                                    i23 &= -113;
                                } else {
                                    function7 = function3;
                                }
                                i25 = i23;
                                if (i21 != 0) {
                                    f11 = fK;
                                    j9Var3 = new j9(false, false, 3, null);
                                    f12 = fH;
                                    function8 = function7;
                                    j13 = jF;
                                    z10 = z7;
                                    modifier4 = modifier2;
                                    x1Var3 = x1VarH;
                                    function9 = function2A;
                                    j14 = jG;
                                    j15 = j12;
                                    i23 = i25;
                                } else {
                                    f11 = fK;
                                    j9Var3 = j9Var;
                                    f12 = fH;
                                    function8 = function7;
                                    j13 = jF;
                                    z10 = z7;
                                    modifier4 = modifier2;
                                    x1Var3 = x1VarH;
                                    function9 = function2A;
                                    j14 = jG;
                                    j15 = j12;
                                }
                            } else {
                                composerD.r();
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
                                j9Var3 = j9Var;
                                f11 = f8;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                            }
                            a0 a0Var = a0.DefaultSpatial;
                            h0VarB = n9.b(a0Var, composerD, 6);
                            h0VarB2 = n9.b(a0Var, composerD, 6);
                            h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                            i26 = (i14 & 896) ^ 384;
                            zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                            objO = composerD.O();
                            if (zR || objO == Composer.INSTANCE.a()) {
                                objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                    public final Object invoke() {
                                        return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                    }
                                };
                                composerD.I(objO);
                            }
                            p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                            objO2 = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO2 == companion.a()) {
                                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO2);
                            }
                            p0Var = (p0) objO2;
                            boolean zR2 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                            i27 = i14 & 14;
                            if (i27 == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = zR2 | z11;
                            objO3 = composerD.O();
                            if (z12 || objO3 == companion.a()) {
                                objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                    public final Object invoke() {
                                        return Function0.D(mcVarT, p0Var, function0);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            kotlin.jvm.functions.Function0 function1 = (kotlin.jvm.functions.Function0) objO3;
                            boolean zR3 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                            if (i27 == 4) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            z14 = zR3 | z13;
                            objO4 = composerD.O();
                            if (z14 || objO4 == companion.a()) {
                                objO4 = new Function1() { // from class: g1.t8
                                    public final Object invoke(Object obj) {
                                        return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                    }
                                };
                                composerD.I(objO4);
                            }
                            Function1 function10 = (Function1) objO4;
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = z.c.b(0.0f, 0.0f, 2, null);
                                composerD.I(objO5);
                            }
                            bVar = (z.b) objO5;
                            boolean zR4 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                            if (i27 == 4) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            z16 = z15 | zR4;
                            objO6 = composerD.O();
                            if (z16 || objO6 == companion.a()) {
                                objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                    public final Object invoke() {
                                        return Function0.A(mcVarT, p0Var, bVar, function0);
                                    }
                                };
                                composerD.I(objO6);
                            }
                            androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function1, mcVarT, j9Var3, bVar, p0Var, function10, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                            composer2 = composerD;
                            if (mcVarT.j()) {
                                composer2.v(748459762);
                                z17 = (i26 <= 256 && composer2.changed(mcVarT)) || (i14 & 384) == 256;
                                objO7 = composer2.O();
                                if (z17 || objO7 == companion.a()) {
                                    objO7 = new f(mcVarT, null);
                                    composer2.I(objO7);
                                }
                                p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                                composer2.t();
                            } else {
                                composer2.v(748521266);
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            mcVar2 = mcVarT;
                            j11 = j15;
                            j9Var2 = j9Var3;
                            modifier3 = modifier4;
                            f9 = f11;
                            z9 = z10;
                            x1Var2 = x1Var3;
                            j9 = j13;
                            j10 = j14;
                            f10 = f12;
                            function6 = function9;
                            function5 = function8;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            j9 = j6;
                            function5 = function3;
                            j9Var2 = j9Var;
                            f9 = f8;
                            z9 = z7;
                            modifier3 = modifier2;
                            mcVar2 = mcVarT;
                            x1Var2 = x1VarH;
                            j10 = j7;
                            f10 = f7;
                            j11 = j8;
                            function6 = function2;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.v8
                                public final Object invoke(Object obj, Object obj2) {
                                    return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i23 |= 3072;
                    if ((i14 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i14 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                mcVarT = T(false, null, composerD, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = n0.f14093a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = n0.f14093a.h(composerD, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = n0.f14093a.f(composerD, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = n0.f14093a.j(composerD, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = f2.f13201a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12641a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                j9Var3 = new j9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                j9Var3 = j9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                mcVarT = T(false, null, composerD, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = n0.f14093a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = n0.f14093a.h(composerD, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = n0.f14093a.f(composerD, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = n0.f14093a.j(composerD, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = f2.f13201a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12641a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                j9Var3 = new j9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                j9Var3 = j9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                        }
                        a0 a0Var2 = a0.DefaultSpatial;
                        h0VarB = n9.b(a0Var2, composerD, 6);
                        h0VarB2 = n9.b(a0Var2, composerD, 6);
                        h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                        i26 = (i14 & 896) ^ 384;
                        zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                        objO = composerD.O();
                        if (zR) {
                            objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                public final Object invoke() {
                                    return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                public final Object invoke() {
                                    return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            composerD.I(objO);
                        }
                        p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0Var = (p0) objO2;
                        boolean zR5 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                        i27 = i14 & 14;
                        if (i27 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = zR5 | z11;
                        objO3 = composerD.O();
                        if (z12) {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                public final Object invoke() {
                                    return Function0.D(mcVarT, p0Var, function0);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                public final Object invoke() {
                                    return Function0.D(mcVarT, p0Var, function0);
                                }
                            };
                            composerD.I(objO3);
                        }
                        kotlin.jvm.functions.Function0 function11 = (kotlin.jvm.functions.Function0) objO3;
                        boolean zR6 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                        if (i27 == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zR6 | z13;
                        objO4 = composerD.O();
                        if (z14) {
                            objO4 = new Function1() { // from class: g1.t8
                                public final Object invoke(Object obj) {
                                    return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.t8
                                public final Object invoke(Object obj) {
                                    return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function1 function12 = (Function1) objO4;
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = z.c.b(0.0f, 0.0f, 2, null);
                            composerD.I(objO5);
                        }
                        bVar = (z.b) objO5;
                        boolean zR7 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                        if (i27 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | zR7;
                        objO6 = composerD.O();
                        if (z16) {
                            objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                public final Object invoke() {
                                    return Function0.A(mcVarT, p0Var, bVar, function0);
                                }
                            };
                            composerD.I(objO6);
                        } else {
                            objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                public final Object invoke() {
                                    return Function0.A(mcVarT, p0Var, bVar, function0);
                                }
                            };
                            composerD.I(objO6);
                        }
                        androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function11, mcVarT, j9Var3, bVar, p0Var, function12, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                        composer2 = composerD;
                        if (mcVarT.j()) {
                            composer2.v(748459762);
                            if (i26 <= 256) {
                            }
                            objO7 = composer2.O();
                            if (z17) {
                                objO7 = new f(mcVarT, null);
                                composer2.I(objO7);
                            } else {
                                objO7 = new f(mcVarT, null);
                                composer2.I(objO7);
                            }
                            p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                            composer2.t();
                        } else {
                            composer2.v(748521266);
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        mcVar2 = mcVarT;
                        j11 = j15;
                        j9Var2 = j9Var3;
                        modifier3 = modifier4;
                        f9 = f11;
                        z9 = z10;
                        x1Var2 = x1Var3;
                        j9 = j13;
                        j10 = j14;
                        f10 = f12;
                        function6 = function9;
                        function5 = function8;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        j9 = j6;
                        function5 = function3;
                        j9Var2 = j9Var;
                        f9 = f8;
                        z9 = z7;
                        modifier3 = modifier2;
                        mcVar2 = mcVarT;
                        x1Var2 = x1VarH;
                        j10 = j7;
                        f10 = f7;
                        j11 = j8;
                        function6 = function2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.v8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                z7 = z6;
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
                    if (composerD.x(f7)) {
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
                    if (composerD.R(function2)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i7 & 48) != 0) {
                    i18 |= ((i8 & 2048) == 0 || !composerD.R(function3)) ? 16 : 32;
                }
                i20 = i18;
                i21 = i8 & 4096;
                if (i21 != 0) {
                    i23 = i20 | 384;
                } else {
                    i22 = i20;
                    if ((i7 & 384) != 0) {
                        if (composerD.changed(j9Var)) {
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
                        i23 |= composerD.R(function4) ? 2048 : 1024;
                    }
                    if ((i14 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i14 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                mcVarT = T(false, null, composerD, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = n0.f14093a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = n0.f14093a.h(composerD, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = n0.f14093a.f(composerD, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = n0.f14093a.j(composerD, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = f2.f13201a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12641a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                j9Var3 = new j9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                j9Var3 = j9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                mcVarT = T(false, null, composerD, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = n0.f14093a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = n0.f14093a.h(composerD, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = n0.f14093a.f(composerD, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = n0.f14093a.j(composerD, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = f2.f13201a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12641a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                j9Var3 = new j9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                j9Var3 = j9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                        }
                        a0 a0Var3 = a0.DefaultSpatial;
                        h0VarB = n9.b(a0Var3, composerD, 6);
                        h0VarB2 = n9.b(a0Var3, composerD, 6);
                        h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                        i26 = (i14 & 896) ^ 384;
                        zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                        objO = composerD.O();
                        if (zR) {
                            objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                public final Object invoke() {
                                    return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                public final Object invoke() {
                                    return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            composerD.I(objO);
                        }
                        p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0Var = (p0) objO2;
                        boolean zR8 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                        i27 = i14 & 14;
                        if (i27 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = zR8 | z11;
                        objO3 = composerD.O();
                        if (z12) {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                public final Object invoke() {
                                    return Function0.D(mcVarT, p0Var, function0);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                public final Object invoke() {
                                    return Function0.D(mcVarT, p0Var, function0);
                                }
                            };
                            composerD.I(objO3);
                        }
                        kotlin.jvm.functions.Function0 function13 = (kotlin.jvm.functions.Function0) objO3;
                        boolean zR9 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                        if (i27 == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zR9 | z13;
                        objO4 = composerD.O();
                        if (z14) {
                            objO4 = new Function1() { // from class: g1.t8
                                public final Object invoke(Object obj) {
                                    return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.t8
                                public final Object invoke(Object obj) {
                                    return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function1 function14 = (Function1) objO4;
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = z.c.b(0.0f, 0.0f, 2, null);
                            composerD.I(objO5);
                        }
                        bVar = (z.b) objO5;
                        boolean zR10 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                        if (i27 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | zR10;
                        objO6 = composerD.O();
                        if (z16) {
                            objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                public final Object invoke() {
                                    return Function0.A(mcVarT, p0Var, bVar, function0);
                                }
                            };
                            composerD.I(objO6);
                        } else {
                            objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                public final Object invoke() {
                                    return Function0.A(mcVarT, p0Var, bVar, function0);
                                }
                            };
                            composerD.I(objO6);
                        }
                        androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function13, mcVarT, j9Var3, bVar, p0Var, function14, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                        composer2 = composerD;
                        if (mcVarT.j()) {
                            composer2.v(748459762);
                            if (i26 <= 256) {
                            }
                            objO7 = composer2.O();
                            if (z17) {
                                objO7 = new f(mcVarT, null);
                                composer2.I(objO7);
                            } else {
                                objO7 = new f(mcVarT, null);
                                composer2.I(objO7);
                            }
                            p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                            composer2.t();
                        } else {
                            composer2.v(748521266);
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        mcVar2 = mcVarT;
                        j11 = j15;
                        j9Var2 = j9Var3;
                        modifier3 = modifier4;
                        f9 = f11;
                        z9 = z10;
                        x1Var2 = x1Var3;
                        j9 = j13;
                        j10 = j14;
                        f10 = f12;
                        function6 = function9;
                        function5 = function8;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        j9 = j6;
                        function5 = function3;
                        j9Var2 = j9Var;
                        f9 = f8;
                        z9 = z7;
                        modifier3 = modifier2;
                        mcVar2 = mcVarT;
                        x1Var2 = x1VarH;
                        j10 = j7;
                        f10 = f7;
                        j11 = j8;
                        function6 = function2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.v8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i23 |= 3072;
                if ((i14 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i14 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    a0 a0Var4 = a0.DefaultSpatial;
                    h0VarB = n9.b(a0Var4, composerD, 6);
                    h0VarB2 = n9.b(a0Var4, composerD, 6);
                    h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                    i26 = (i14 & 896) ^ 384;
                    zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                    objO = composerD.O();
                    if (zR) {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0Var = (p0) objO2;
                    boolean zR11 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR11 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    }
                    kotlin.jvm.functions.Function0 function15 = (kotlin.jvm.functions.Function0) objO3;
                    boolean zR12 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zR12 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function1 function16 = (Function1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = z.c.b(0.0f, 0.0f, 2, null);
                        composerD.I(objO5);
                    }
                    bVar = (z.b) objO5;
                    boolean zR13 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                    if (i27 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zR13;
                    objO6 = composerD.O();
                    if (z16) {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    }
                    androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function15, mcVarT, j9Var3, bVar, p0Var, function16, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                    composer2 = composerD;
                    if (mcVarT.j()) {
                        composer2.v(748459762);
                        if (i26 <= 256) {
                        }
                        objO7 = composer2.O();
                        if (z17) {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        } else {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        }
                        p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                        composer2.t();
                    } else {
                        composer2.v(748521266);
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    mcVar2 = mcVarT;
                    j11 = j15;
                    j9Var2 = j9Var3;
                    modifier3 = modifier4;
                    f9 = f11;
                    z9 = z10;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    j9 = j6;
                    function5 = function3;
                    j9Var2 = j9Var;
                    f9 = f8;
                    z9 = z7;
                    modifier3 = modifier2;
                    mcVar2 = mcVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            f8 = f6;
            i12 = i8 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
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
                    if (composerD.x(f7)) {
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
                    if (composerD.R(function2)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i7 & 48) != 0) {
                    i18 |= ((i8 & 2048) == 0 || !composerD.R(function3)) ? 16 : 32;
                }
                i20 = i18;
                i21 = i8 & 4096;
                if (i21 != 0) {
                    i23 = i20 | 384;
                } else {
                    i22 = i20;
                    if ((i7 & 384) != 0) {
                        if (composerD.changed(j9Var)) {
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
                        i23 |= composerD.R(function4) ? 2048 : 1024;
                    }
                    if ((i14 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i14 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                mcVarT = T(false, null, composerD, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = n0.f14093a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = n0.f14093a.h(composerD, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = n0.f14093a.f(composerD, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = n0.f14093a.j(composerD, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = f2.f13201a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12641a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                j9Var3 = new j9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                j9Var3 = j9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                mcVarT = T(false, null, composerD, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = n0.f14093a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = n0.f14093a.h(composerD, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = n0.f14093a.f(composerD, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = n0.f14093a.j(composerD, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = f2.f13201a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12641a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                j9Var3 = new j9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                j9Var3 = j9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                        }
                        a0 a0Var5 = a0.DefaultSpatial;
                        h0VarB = n9.b(a0Var5, composerD, 6);
                        h0VarB2 = n9.b(a0Var5, composerD, 6);
                        h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                        i26 = (i14 & 896) ^ 384;
                        zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                        objO = composerD.O();
                        if (zR) {
                            objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                public final Object invoke() {
                                    return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                public final Object invoke() {
                                    return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            composerD.I(objO);
                        }
                        p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0Var = (p0) objO2;
                        boolean zR14 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                        i27 = i14 & 14;
                        if (i27 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = zR14 | z11;
                        objO3 = composerD.O();
                        if (z12) {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                public final Object invoke() {
                                    return Function0.D(mcVarT, p0Var, function0);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                public final Object invoke() {
                                    return Function0.D(mcVarT, p0Var, function0);
                                }
                            };
                            composerD.I(objO3);
                        }
                        kotlin.jvm.functions.Function0 function17 = (kotlin.jvm.functions.Function0) objO3;
                        boolean zR15 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                        if (i27 == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zR15 | z13;
                        objO4 = composerD.O();
                        if (z14) {
                            objO4 = new Function1() { // from class: g1.t8
                                public final Object invoke(Object obj) {
                                    return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.t8
                                public final Object invoke(Object obj) {
                                    return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function1 function18 = (Function1) objO4;
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = z.c.b(0.0f, 0.0f, 2, null);
                            composerD.I(objO5);
                        }
                        bVar = (z.b) objO5;
                        boolean zR16 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                        if (i27 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | zR16;
                        objO6 = composerD.O();
                        if (z16) {
                            objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                public final Object invoke() {
                                    return Function0.A(mcVarT, p0Var, bVar, function0);
                                }
                            };
                            composerD.I(objO6);
                        } else {
                            objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                public final Object invoke() {
                                    return Function0.A(mcVarT, p0Var, bVar, function0);
                                }
                            };
                            composerD.I(objO6);
                        }
                        androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function17, mcVarT, j9Var3, bVar, p0Var, function18, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                        composer2 = composerD;
                        if (mcVarT.j()) {
                            composer2.v(748459762);
                            if (i26 <= 256) {
                            }
                            objO7 = composer2.O();
                            if (z17) {
                                objO7 = new f(mcVarT, null);
                                composer2.I(objO7);
                            } else {
                                objO7 = new f(mcVarT, null);
                                composer2.I(objO7);
                            }
                            p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                            composer2.t();
                        } else {
                            composer2.v(748521266);
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        mcVar2 = mcVarT;
                        j11 = j15;
                        j9Var2 = j9Var3;
                        modifier3 = modifier4;
                        f9 = f11;
                        z9 = z10;
                        x1Var2 = x1Var3;
                        j9 = j13;
                        j10 = j14;
                        f10 = f12;
                        function6 = function9;
                        function5 = function8;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        j9 = j6;
                        function5 = function3;
                        j9Var2 = j9Var;
                        f9 = f8;
                        z9 = z7;
                        modifier3 = modifier2;
                        mcVar2 = mcVarT;
                        x1Var2 = x1VarH;
                        j10 = j7;
                        f10 = f7;
                        j11 = j8;
                        function6 = function2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.v8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i23 |= 3072;
                if ((i14 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i14 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    a0 a0Var6 = a0.DefaultSpatial;
                    h0VarB = n9.b(a0Var6, composerD, 6);
                    h0VarB2 = n9.b(a0Var6, composerD, 6);
                    h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                    i26 = (i14 & 896) ^ 384;
                    zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                    objO = composerD.O();
                    if (zR) {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0Var = (p0) objO2;
                    boolean zR17 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR17 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    }
                    kotlin.jvm.functions.Function0 function19 = (kotlin.jvm.functions.Function0) objO3;
                    boolean zR18 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zR18 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function1 function110 = (Function1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = z.c.b(0.0f, 0.0f, 2, null);
                        composerD.I(objO5);
                    }
                    bVar = (z.b) objO5;
                    boolean zR19 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                    if (i27 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zR19;
                    objO6 = composerD.O();
                    if (z16) {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    }
                    androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function19, mcVarT, j9Var3, bVar, p0Var, function110, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                    composer2 = composerD;
                    if (mcVarT.j()) {
                        composer2.v(748459762);
                        if (i26 <= 256) {
                        }
                        objO7 = composer2.O();
                        if (z17) {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        } else {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        }
                        p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                        composer2.t();
                    } else {
                        composer2.v(748521266);
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    mcVar2 = mcVarT;
                    j11 = j15;
                    j9Var2 = j9Var3;
                    modifier3 = modifier4;
                    f9 = f11;
                    z9 = z10;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    j9 = j6;
                    function5 = function3;
                    j9Var2 = j9Var;
                    f9 = f8;
                    z9 = z7;
                    modifier3 = modifier2;
                    mcVar2 = mcVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z7 = z6;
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
                if (composerD.x(f7)) {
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
                if (composerD.R(function2)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i7 & 48) != 0) {
                i18 |= ((i8 & 2048) == 0 || !composerD.R(function3)) ? 16 : 32;
            }
            i20 = i18;
            i21 = i8 & 4096;
            if (i21 != 0) {
                i23 = i20 | 384;
            } else {
                i22 = i20;
                if ((i7 & 384) != 0) {
                    if (composerD.changed(j9Var)) {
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
                    i23 |= composerD.R(function4) ? 2048 : 1024;
                }
                if ((i14 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i14 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    a0 a0Var7 = a0.DefaultSpatial;
                    h0VarB = n9.b(a0Var7, composerD, 6);
                    h0VarB2 = n9.b(a0Var7, composerD, 6);
                    h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                    i26 = (i14 & 896) ^ 384;
                    zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                    objO = composerD.O();
                    if (zR) {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0Var = (p0) objO2;
                    boolean zR110 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR110 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    }
                    kotlin.jvm.functions.Function0 function111 = (kotlin.jvm.functions.Function0) objO3;
                    boolean zR111 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zR111 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function1 function112 = (Function1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = z.c.b(0.0f, 0.0f, 2, null);
                        composerD.I(objO5);
                    }
                    bVar = (z.b) objO5;
                    boolean zR112 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                    if (i27 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zR112;
                    objO6 = composerD.O();
                    if (z16) {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    }
                    androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function111, mcVarT, j9Var3, bVar, p0Var, function112, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                    composer2 = composerD;
                    if (mcVarT.j()) {
                        composer2.v(748459762);
                        if (i26 <= 256) {
                        }
                        objO7 = composer2.O();
                        if (z17) {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        } else {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        }
                        p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                        composer2.t();
                    } else {
                        composer2.v(748521266);
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    mcVar2 = mcVarT;
                    j11 = j15;
                    j9Var2 = j9Var3;
                    modifier3 = modifier4;
                    f9 = f11;
                    z9 = z10;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    j9 = j6;
                    function5 = function3;
                    j9Var2 = j9Var;
                    f9 = f8;
                    z9 = z7;
                    modifier3 = modifier2;
                    mcVar2 = mcVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i23 |= 3072;
            if ((i14 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i14 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        mcVarT = T(false, null, composerD, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = n0.f14093a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = n0.f14093a.h(composerD, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = n0.f14093a.f(composerD, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = n0.f14093a.j(composerD, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = f2.f13201a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12641a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        j9Var3 = new j9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        j9Var3 = j9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        mcVarT = T(false, null, composerD, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = n0.f14093a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = n0.f14093a.h(composerD, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = n0.f14093a.f(composerD, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = n0.f14093a.j(composerD, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = f2.f13201a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12641a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        j9Var3 = new j9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        j9Var3 = j9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                }
                a0 a0Var8 = a0.DefaultSpatial;
                h0VarB = n9.b(a0Var8, composerD, 6);
                h0VarB2 = n9.b(a0Var8, composerD, 6);
                h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                i26 = (i14 & 896) ^ 384;
                zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                objO = composerD.O();
                if (zR) {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                        public final Object invoke() {
                            return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                        public final Object invoke() {
                            return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    composerD.I(objO);
                }
                p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0Var = (p0) objO2;
                boolean zR113 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                i27 = i14 & 14;
                if (i27 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zR113 | z11;
                objO3 = composerD.O();
                if (z12) {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                        public final Object invoke() {
                            return Function0.D(mcVarT, p0Var, function0);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                        public final Object invoke() {
                            return Function0.D(mcVarT, p0Var, function0);
                        }
                    };
                    composerD.I(objO3);
                }
                kotlin.jvm.functions.Function0 function113 = (kotlin.jvm.functions.Function0) objO3;
                boolean zR114 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                if (i27 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zR114 | z13;
                objO4 = composerD.O();
                if (z14) {
                    objO4 = new Function1() { // from class: g1.t8
                        public final Object invoke(Object obj) {
                            return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.t8
                        public final Object invoke(Object obj) {
                            return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    composerD.I(objO4);
                }
                Function1 function114 = (Function1) objO4;
                objO5 = composerD.O();
                if (objO5 == companion.a()) {
                    objO5 = z.c.b(0.0f, 0.0f, 2, null);
                    composerD.I(objO5);
                }
                bVar = (z.b) objO5;
                boolean zR115 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                if (i27 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zR115;
                objO6 = composerD.O();
                if (z16) {
                    objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                        public final Object invoke() {
                            return Function0.A(mcVarT, p0Var, bVar, function0);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                        public final Object invoke() {
                            return Function0.A(mcVarT, p0Var, bVar, function0);
                        }
                    };
                    composerD.I(objO6);
                }
                androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function113, mcVarT, j9Var3, bVar, p0Var, function114, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                composer2 = composerD;
                if (mcVarT.j()) {
                    composer2.v(748459762);
                    if (i26 <= 256) {
                    }
                    objO7 = composer2.O();
                    if (z17) {
                        objO7 = new f(mcVarT, null);
                        composer2.I(objO7);
                    } else {
                        objO7 = new f(mcVarT, null);
                        composer2.I(objO7);
                    }
                    p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                    composer2.t();
                } else {
                    composer2.v(748521266);
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                mcVar2 = mcVarT;
                j11 = j15;
                j9Var2 = j9Var3;
                modifier3 = modifier4;
                f9 = f11;
                z9 = z10;
                x1Var2 = x1Var3;
                j9 = j13;
                j10 = j14;
                f10 = f12;
                function6 = function9;
                function5 = function8;
            } else {
                composer2 = composerD;
                composer2.r();
                j9 = j6;
                function5 = function3;
                j9Var2 = j9Var;
                f9 = f8;
                z9 = z7;
                modifier3 = modifier2;
                mcVar2 = mcVarT;
                x1Var2 = x1VarH;
                j10 = j7;
                f10 = f7;
                j11 = j8;
                function6 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.v8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        modifier2 = modifier;
        if ((i6 & 384) == 0) {
            if ((i8 & 4) == 0) {
                mcVarT = mcVar;
                if (composerD.changed(mcVarT)) {
                }
                i9 |= i33;
            } else {
                mcVarT = mcVar;
            }
            i9 |= i33;
        } else {
            mcVarT = mcVar;
        }
        i10 = i8 & 8;
        if (i10 != 0) {
            if ((i6 & 3072) == 0) {
                f8 = f6;
                if (composerD.x(f8)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i9 |= i11;
            }
            i12 = i8 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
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
                    if (composerD.x(f7)) {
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
                    if (composerD.R(function2)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i7 & 48) != 0) {
                    i18 |= ((i8 & 2048) == 0 || !composerD.R(function3)) ? 16 : 32;
                }
                i20 = i18;
                i21 = i8 & 4096;
                if (i21 != 0) {
                    i23 = i20 | 384;
                } else {
                    i22 = i20;
                    if ((i7 & 384) != 0) {
                        if (composerD.changed(j9Var)) {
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
                        i23 |= composerD.R(function4) ? 2048 : 1024;
                    }
                    if ((i14 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i14 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                mcVarT = T(false, null, composerD, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = n0.f14093a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = n0.f14093a.h(composerD, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = n0.f14093a.f(composerD, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = n0.f14093a.j(composerD, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = f2.f13201a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12641a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                j9Var3 = new j9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                j9Var3 = j9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 4) != 0) {
                                i14 &= -897;
                                mcVarT = T(false, null, composerD, 0, 3);
                            }
                            if (i10 != 0) {
                                fK = n0.f14093a.k();
                            } else {
                                fK = f8;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                i14 &= -458753;
                                x1VarH = n0.f14093a.h(composerD, 6);
                            }
                            if ((i8 & 64) != 0) {
                                jF = n0.f14093a.f(composerD, 6);
                                i14 &= -3670017;
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                                i14 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if (i15 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f7;
                            }
                            if ((i8 & 512) != 0) {
                                j12 = n0.f14093a.j(composerD, 6);
                                i14 &= -1879048193;
                            } else {
                                j12 = j8;
                            }
                            if (i17 != 0) {
                                function2A = f2.f13201a.a();
                            } else {
                                function2A = function2;
                            }
                            if ((i8 & 2048) != 0) {
                                function7 = a.f12641a;
                                i23 &= -113;
                            } else {
                                function7 = function3;
                            }
                            i25 = i23;
                            if (i21 != 0) {
                                f11 = fK;
                                j9Var3 = new j9(false, false, 3, null);
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                                i23 = i25;
                            } else {
                                f11 = fK;
                                j9Var3 = j9Var;
                                f12 = fH;
                                function8 = function7;
                                j13 = jF;
                                z10 = z7;
                                modifier4 = modifier2;
                                x1Var3 = x1VarH;
                                function9 = function2A;
                                j14 = jG;
                                j15 = j12;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                        }
                        a0 a0Var9 = a0.DefaultSpatial;
                        h0VarB = n9.b(a0Var9, composerD, 6);
                        h0VarB2 = n9.b(a0Var9, composerD, 6);
                        h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                        i26 = (i14 & 896) ^ 384;
                        zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                        objO = composerD.O();
                        if (zR) {
                            objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                public final Object invoke() {
                                    return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                                public final Object invoke() {
                                    return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                                }
                            };
                            composerD.I(objO);
                        }
                        p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0Var = (p0) objO2;
                        boolean zR116 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                        i27 = i14 & 14;
                        if (i27 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = zR116 | z11;
                        objO3 = composerD.O();
                        if (z12) {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                public final Object invoke() {
                                    return Function0.D(mcVarT, p0Var, function0);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                                public final Object invoke() {
                                    return Function0.D(mcVarT, p0Var, function0);
                                }
                            };
                            composerD.I(objO3);
                        }
                        kotlin.jvm.functions.Function0 function115 = (kotlin.jvm.functions.Function0) objO3;
                        boolean zR117 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                        if (i27 == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zR117 | z13;
                        objO4 = composerD.O();
                        if (z14) {
                            objO4 = new Function1() { // from class: g1.t8
                                public final Object invoke(Object obj) {
                                    return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.t8
                                public final Object invoke(Object obj) {
                                    return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function1 function116 = (Function1) objO4;
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = z.c.b(0.0f, 0.0f, 2, null);
                            composerD.I(objO5);
                        }
                        bVar = (z.b) objO5;
                        boolean zR118 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                        if (i27 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | zR118;
                        objO6 = composerD.O();
                        if (z16) {
                            objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                public final Object invoke() {
                                    return Function0.A(mcVarT, p0Var, bVar, function0);
                                }
                            };
                            composerD.I(objO6);
                        } else {
                            objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                                public final Object invoke() {
                                    return Function0.A(mcVarT, p0Var, bVar, function0);
                                }
                            };
                            composerD.I(objO6);
                        }
                        androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function115, mcVarT, j9Var3, bVar, p0Var, function116, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                        composer2 = composerD;
                        if (mcVarT.j()) {
                            composer2.v(748459762);
                            if (i26 <= 256) {
                            }
                            objO7 = composer2.O();
                            if (z17) {
                                objO7 = new f(mcVarT, null);
                                composer2.I(objO7);
                            } else {
                                objO7 = new f(mcVarT, null);
                                composer2.I(objO7);
                            }
                            p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                            composer2.t();
                        } else {
                            composer2.v(748521266);
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        mcVar2 = mcVarT;
                        j11 = j15;
                        j9Var2 = j9Var3;
                        modifier3 = modifier4;
                        f9 = f11;
                        z9 = z10;
                        x1Var2 = x1Var3;
                        j9 = j13;
                        j10 = j14;
                        f10 = f12;
                        function6 = function9;
                        function5 = function8;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        j9 = j6;
                        function5 = function3;
                        j9Var2 = j9Var;
                        f9 = f8;
                        z9 = z7;
                        modifier3 = modifier2;
                        mcVar2 = mcVarT;
                        x1Var2 = x1VarH;
                        j10 = j7;
                        f10 = f7;
                        j11 = j8;
                        function6 = function2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.v8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i23 |= 3072;
                if ((i14 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i14 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    a0 a0Var10 = a0.DefaultSpatial;
                    h0VarB = n9.b(a0Var10, composerD, 6);
                    h0VarB2 = n9.b(a0Var10, composerD, 6);
                    h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                    i26 = (i14 & 896) ^ 384;
                    zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                    objO = composerD.O();
                    if (zR) {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0Var = (p0) objO2;
                    boolean zR119 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR119 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    }
                    kotlin.jvm.functions.Function0 function117 = (kotlin.jvm.functions.Function0) objO3;
                    boolean zR1110 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zR1110 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function1 function118 = (Function1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = z.c.b(0.0f, 0.0f, 2, null);
                        composerD.I(objO5);
                    }
                    bVar = (z.b) objO5;
                    boolean zR1111 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                    if (i27 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zR1111;
                    objO6 = composerD.O();
                    if (z16) {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    }
                    androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function117, mcVarT, j9Var3, bVar, p0Var, function118, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                    composer2 = composerD;
                    if (mcVarT.j()) {
                        composer2.v(748459762);
                        if (i26 <= 256) {
                        }
                        objO7 = composer2.O();
                        if (z17) {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        } else {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        }
                        p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                        composer2.t();
                    } else {
                        composer2.v(748521266);
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    mcVar2 = mcVarT;
                    j11 = j15;
                    j9Var2 = j9Var3;
                    modifier3 = modifier4;
                    f9 = f11;
                    z9 = z10;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    j9 = j6;
                    function5 = function3;
                    j9Var2 = j9Var;
                    f9 = f8;
                    z9 = z7;
                    modifier3 = modifier2;
                    mcVar2 = mcVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z7 = z6;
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
                if (composerD.x(f7)) {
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
                if (composerD.R(function2)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i7 & 48) != 0) {
                i18 |= ((i8 & 2048) == 0 || !composerD.R(function3)) ? 16 : 32;
            }
            i20 = i18;
            i21 = i8 & 4096;
            if (i21 != 0) {
                i23 = i20 | 384;
            } else {
                i22 = i20;
                if ((i7 & 384) != 0) {
                    if (composerD.changed(j9Var)) {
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
                    i23 |= composerD.R(function4) ? 2048 : 1024;
                }
                if ((i14 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i14 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    a0 a0Var11 = a0.DefaultSpatial;
                    h0VarB = n9.b(a0Var11, composerD, 6);
                    h0VarB2 = n9.b(a0Var11, composerD, 6);
                    h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                    i26 = (i14 & 896) ^ 384;
                    zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                    objO = composerD.O();
                    if (zR) {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0Var = (p0) objO2;
                    boolean zR1112 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR1112 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    }
                    kotlin.jvm.functions.Function0 function119 = (kotlin.jvm.functions.Function0) objO3;
                    boolean zR1113 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zR1113 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function1 function1110 = (Function1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = z.c.b(0.0f, 0.0f, 2, null);
                        composerD.I(objO5);
                    }
                    bVar = (z.b) objO5;
                    boolean zR1114 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                    if (i27 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zR1114;
                    objO6 = composerD.O();
                    if (z16) {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    }
                    androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function119, mcVarT, j9Var3, bVar, p0Var, function1110, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                    composer2 = composerD;
                    if (mcVarT.j()) {
                        composer2.v(748459762);
                        if (i26 <= 256) {
                        }
                        objO7 = composer2.O();
                        if (z17) {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        } else {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        }
                        p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                        composer2.t();
                    } else {
                        composer2.v(748521266);
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    mcVar2 = mcVarT;
                    j11 = j15;
                    j9Var2 = j9Var3;
                    modifier3 = modifier4;
                    f9 = f11;
                    z9 = z10;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    j9 = j6;
                    function5 = function3;
                    j9Var2 = j9Var;
                    f9 = f8;
                    z9 = z7;
                    modifier3 = modifier2;
                    mcVar2 = mcVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i23 |= 3072;
            if ((i14 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i14 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        mcVarT = T(false, null, composerD, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = n0.f14093a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = n0.f14093a.h(composerD, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = n0.f14093a.f(composerD, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = n0.f14093a.j(composerD, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = f2.f13201a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12641a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        j9Var3 = new j9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        j9Var3 = j9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        mcVarT = T(false, null, composerD, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = n0.f14093a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = n0.f14093a.h(composerD, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = n0.f14093a.f(composerD, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = n0.f14093a.j(composerD, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = f2.f13201a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12641a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        j9Var3 = new j9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        j9Var3 = j9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                }
                a0 a0Var12 = a0.DefaultSpatial;
                h0VarB = n9.b(a0Var12, composerD, 6);
                h0VarB2 = n9.b(a0Var12, composerD, 6);
                h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                i26 = (i14 & 896) ^ 384;
                zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                objO = composerD.O();
                if (zR) {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                        public final Object invoke() {
                            return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                        public final Object invoke() {
                            return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    composerD.I(objO);
                }
                p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0Var = (p0) objO2;
                boolean zR1115 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                i27 = i14 & 14;
                if (i27 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zR1115 | z11;
                objO3 = composerD.O();
                if (z12) {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                        public final Object invoke() {
                            return Function0.D(mcVarT, p0Var, function0);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                        public final Object invoke() {
                            return Function0.D(mcVarT, p0Var, function0);
                        }
                    };
                    composerD.I(objO3);
                }
                kotlin.jvm.functions.Function0 function1111 = (kotlin.jvm.functions.Function0) objO3;
                boolean zR1116 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                if (i27 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zR1116 | z13;
                objO4 = composerD.O();
                if (z14) {
                    objO4 = new Function1() { // from class: g1.t8
                        public final Object invoke(Object obj) {
                            return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.t8
                        public final Object invoke(Object obj) {
                            return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    composerD.I(objO4);
                }
                Function1 function1112 = (Function1) objO4;
                objO5 = composerD.O();
                if (objO5 == companion.a()) {
                    objO5 = z.c.b(0.0f, 0.0f, 2, null);
                    composerD.I(objO5);
                }
                bVar = (z.b) objO5;
                boolean zR1117 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                if (i27 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zR1117;
                objO6 = composerD.O();
                if (z16) {
                    objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                        public final Object invoke() {
                            return Function0.A(mcVarT, p0Var, bVar, function0);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                        public final Object invoke() {
                            return Function0.A(mcVarT, p0Var, bVar, function0);
                        }
                    };
                    composerD.I(objO6);
                }
                androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function1111, mcVarT, j9Var3, bVar, p0Var, function1112, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                composer2 = composerD;
                if (mcVarT.j()) {
                    composer2.v(748459762);
                    if (i26 <= 256) {
                    }
                    objO7 = composer2.O();
                    if (z17) {
                        objO7 = new f(mcVarT, null);
                        composer2.I(objO7);
                    } else {
                        objO7 = new f(mcVarT, null);
                        composer2.I(objO7);
                    }
                    p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                    composer2.t();
                } else {
                    composer2.v(748521266);
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                mcVar2 = mcVarT;
                j11 = j15;
                j9Var2 = j9Var3;
                modifier3 = modifier4;
                f9 = f11;
                z9 = z10;
                x1Var2 = x1Var3;
                j9 = j13;
                j10 = j14;
                f10 = f12;
                function6 = function9;
                function5 = function8;
            } else {
                composer2 = composerD;
                composer2.r();
                j9 = j6;
                function5 = function3;
                j9Var2 = j9Var;
                f9 = f8;
                z9 = z7;
                modifier3 = modifier2;
                mcVar2 = mcVarT;
                x1Var2 = x1VarH;
                j10 = j7;
                f10 = f7;
                j11 = j8;
                function6 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.v8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        f8 = f6;
        i12 = i8 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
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
                if (composerD.x(f7)) {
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
                if (composerD.R(function2)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i7 & 48) != 0) {
                i18 |= ((i8 & 2048) == 0 || !composerD.R(function3)) ? 16 : 32;
            }
            i20 = i18;
            i21 = i8 & 4096;
            if (i21 != 0) {
                i23 = i20 | 384;
            } else {
                i22 = i20;
                if ((i7 & 384) != 0) {
                    if (composerD.changed(j9Var)) {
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
                    i23 |= composerD.R(function4) ? 2048 : 1024;
                }
                if ((i14 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i14 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    } else {
                        if (i32 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 4) != 0) {
                            i14 &= -897;
                            mcVarT = T(false, null, composerD, 0, 3);
                        }
                        if (i10 != 0) {
                            fK = n0.f14093a.k();
                        } else {
                            fK = f8;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            i14 &= -458753;
                            x1VarH = n0.f14093a.h(composerD, 6);
                        }
                        if ((i8 & 64) != 0) {
                            jF = n0.f14093a.f(composerD, 6);
                            i14 &= -3670017;
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                            i14 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if (i15 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f7;
                        }
                        if ((i8 & 512) != 0) {
                            j12 = n0.f14093a.j(composerD, 6);
                            i14 &= -1879048193;
                        } else {
                            j12 = j8;
                        }
                        if (i17 != 0) {
                            function2A = f2.f13201a.a();
                        } else {
                            function2A = function2;
                        }
                        if ((i8 & 2048) != 0) {
                            function7 = a.f12641a;
                            i23 &= -113;
                        } else {
                            function7 = function3;
                        }
                        i25 = i23;
                        if (i21 != 0) {
                            f11 = fK;
                            j9Var3 = new j9(false, false, 3, null);
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                            i23 = i25;
                        } else {
                            f11 = fK;
                            j9Var3 = j9Var;
                            f12 = fH;
                            function8 = function7;
                            j13 = jF;
                            z10 = z7;
                            modifier4 = modifier2;
                            x1Var3 = x1VarH;
                            function9 = function2A;
                            j14 = jG;
                            j15 = j12;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                    }
                    a0 a0Var13 = a0.DefaultSpatial;
                    h0VarB = n9.b(a0Var13, composerD, 6);
                    h0VarB2 = n9.b(a0Var13, composerD, 6);
                    h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                    i26 = (i14 & 896) ^ 384;
                    zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                    objO = composerD.O();
                    if (zR) {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                            public final Object invoke() {
                                return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                            }
                        };
                        composerD.I(objO);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0Var = (p0) objO2;
                    boolean zR1118 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                    i27 = i14 & 14;
                    if (i27 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR1118 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                            public final Object invoke() {
                                return Function0.D(mcVarT, p0Var, function0);
                            }
                        };
                        composerD.I(objO3);
                    }
                    kotlin.jvm.functions.Function0 function1113 = (kotlin.jvm.functions.Function0) objO3;
                    boolean zR1119 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                    if (i27 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zR1119 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.t8
                            public final Object invoke(Object obj) {
                                return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function1 function1114 = (Function1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = z.c.b(0.0f, 0.0f, 2, null);
                        composerD.I(objO5);
                    }
                    bVar = (z.b) objO5;
                    boolean zR11110 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                    if (i27 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zR11110;
                    objO6 = composerD.O();
                    if (z16) {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                            public final Object invoke() {
                                return Function0.A(mcVarT, p0Var, bVar, function0);
                            }
                        };
                        composerD.I(objO6);
                    }
                    androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function1113, mcVarT, j9Var3, bVar, p0Var, function1114, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                    composer2 = composerD;
                    if (mcVarT.j()) {
                        composer2.v(748459762);
                        if (i26 <= 256) {
                        }
                        objO7 = composer2.O();
                        if (z17) {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        } else {
                            objO7 = new f(mcVarT, null);
                            composer2.I(objO7);
                        }
                        p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                        composer2.t();
                    } else {
                        composer2.v(748521266);
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    mcVar2 = mcVarT;
                    j11 = j15;
                    j9Var2 = j9Var3;
                    modifier3 = modifier4;
                    f9 = f11;
                    z9 = z10;
                    x1Var2 = x1Var3;
                    j9 = j13;
                    j10 = j14;
                    f10 = f12;
                    function6 = function9;
                    function5 = function8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    j9 = j6;
                    function5 = function3;
                    j9Var2 = j9Var;
                    f9 = f8;
                    z9 = z7;
                    modifier3 = modifier2;
                    mcVar2 = mcVarT;
                    x1Var2 = x1VarH;
                    j10 = j7;
                    f10 = f7;
                    j11 = j8;
                    function6 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i23 |= 3072;
            if ((i14 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i14 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        mcVarT = T(false, null, composerD, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = n0.f14093a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = n0.f14093a.h(composerD, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = n0.f14093a.f(composerD, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = n0.f14093a.j(composerD, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = f2.f13201a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12641a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        j9Var3 = new j9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        j9Var3 = j9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        mcVarT = T(false, null, composerD, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = n0.f14093a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = n0.f14093a.h(composerD, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = n0.f14093a.f(composerD, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = n0.f14093a.j(composerD, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = f2.f13201a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12641a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        j9Var3 = new j9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        j9Var3 = j9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                }
                a0 a0Var14 = a0.DefaultSpatial;
                h0VarB = n9.b(a0Var14, composerD, 6);
                h0VarB2 = n9.b(a0Var14, composerD, 6);
                h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                i26 = (i14 & 896) ^ 384;
                zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                objO = composerD.O();
                if (zR) {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                        public final Object invoke() {
                            return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                        public final Object invoke() {
                            return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    composerD.I(objO);
                }
                p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0Var = (p0) objO2;
                boolean zR11111 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                i27 = i14 & 14;
                if (i27 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zR11111 | z11;
                objO3 = composerD.O();
                if (z12) {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                        public final Object invoke() {
                            return Function0.D(mcVarT, p0Var, function0);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                        public final Object invoke() {
                            return Function0.D(mcVarT, p0Var, function0);
                        }
                    };
                    composerD.I(objO3);
                }
                kotlin.jvm.functions.Function0 function1115 = (kotlin.jvm.functions.Function0) objO3;
                boolean zR11112 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                if (i27 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zR11112 | z13;
                objO4 = composerD.O();
                if (z14) {
                    objO4 = new Function1() { // from class: g1.t8
                        public final Object invoke(Object obj) {
                            return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.t8
                        public final Object invoke(Object obj) {
                            return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    composerD.I(objO4);
                }
                Function1 function1116 = (Function1) objO4;
                objO5 = composerD.O();
                if (objO5 == companion.a()) {
                    objO5 = z.c.b(0.0f, 0.0f, 2, null);
                    composerD.I(objO5);
                }
                bVar = (z.b) objO5;
                boolean zR11113 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                if (i27 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zR11113;
                objO6 = composerD.O();
                if (z16) {
                    objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                        public final Object invoke() {
                            return Function0.A(mcVarT, p0Var, bVar, function0);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                        public final Object invoke() {
                            return Function0.A(mcVarT, p0Var, bVar, function0);
                        }
                    };
                    composerD.I(objO6);
                }
                androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function1115, mcVarT, j9Var3, bVar, p0Var, function1116, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                composer2 = composerD;
                if (mcVarT.j()) {
                    composer2.v(748459762);
                    if (i26 <= 256) {
                    }
                    objO7 = composer2.O();
                    if (z17) {
                        objO7 = new f(mcVarT, null);
                        composer2.I(objO7);
                    } else {
                        objO7 = new f(mcVarT, null);
                        composer2.I(objO7);
                    }
                    p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                    composer2.t();
                } else {
                    composer2.v(748521266);
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                mcVar2 = mcVarT;
                j11 = j15;
                j9Var2 = j9Var3;
                modifier3 = modifier4;
                f9 = f11;
                z9 = z10;
                x1Var2 = x1Var3;
                j9 = j13;
                j10 = j14;
                f10 = f12;
                function6 = function9;
                function5 = function8;
            } else {
                composer2 = composerD;
                composer2.r();
                j9 = j6;
                function5 = function3;
                j9Var2 = j9Var;
                f9 = f8;
                z9 = z7;
                modifier3 = modifier2;
                mcVar2 = mcVarT;
                x1Var2 = x1VarH;
                j10 = j7;
                f10 = f7;
                j11 = j8;
                function6 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.v8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        z7 = z6;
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
            if (composerD.x(f7)) {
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
            if (composerD.R(function2)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i18 = i7 | i19;
        } else {
            i18 = i7;
        }
        if ((i7 & 48) != 0) {
            i18 |= ((i8 & 2048) == 0 || !composerD.R(function3)) ? 16 : 32;
        }
        i20 = i18;
        i21 = i8 & 4096;
        if (i21 != 0) {
            i23 = i20 | 384;
        } else {
            i22 = i20;
            if ((i7 & 384) != 0) {
                if (composerD.changed(j9Var)) {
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
                i23 |= composerD.R(function4) ? 2048 : 1024;
            }
            if ((i14 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i14 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        mcVarT = T(false, null, composerD, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = n0.f14093a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = n0.f14093a.h(composerD, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = n0.f14093a.f(composerD, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = n0.f14093a.j(composerD, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = f2.f13201a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12641a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        j9Var3 = new j9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        j9Var3 = j9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                } else {
                    if (i32 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 4) != 0) {
                        i14 &= -897;
                        mcVarT = T(false, null, composerD, 0, 3);
                    }
                    if (i10 != 0) {
                        fK = n0.f14093a.k();
                    } else {
                        fK = f8;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        i14 &= -458753;
                        x1VarH = n0.f14093a.h(composerD, 6);
                    }
                    if ((i8 & 64) != 0) {
                        jF = n0.f14093a.f(composerD, 6);
                        i14 &= -3670017;
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                        i14 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if (i15 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f7;
                    }
                    if ((i8 & 512) != 0) {
                        j12 = n0.f14093a.j(composerD, 6);
                        i14 &= -1879048193;
                    } else {
                        j12 = j8;
                    }
                    if (i17 != 0) {
                        function2A = f2.f13201a.a();
                    } else {
                        function2A = function2;
                    }
                    if ((i8 & 2048) != 0) {
                        function7 = a.f12641a;
                        i23 &= -113;
                    } else {
                        function7 = function3;
                    }
                    i25 = i23;
                    if (i21 != 0) {
                        f11 = fK;
                        j9Var3 = new j9(false, false, 3, null);
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                        i23 = i25;
                    } else {
                        f11 = fK;
                        j9Var3 = j9Var;
                        f12 = fH;
                        function8 = function7;
                        j13 = jF;
                        z10 = z7;
                        modifier4 = modifier2;
                        x1Var3 = x1VarH;
                        function9 = function2A;
                        j14 = jG;
                        j15 = j12;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                }
                a0 a0Var15 = a0.DefaultSpatial;
                h0VarB = n9.b(a0Var15, composerD, 6);
                h0VarB2 = n9.b(a0Var15, composerD, 6);
                h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
                i26 = (i14 & 896) ^ 384;
                zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
                objO = composerD.O();
                if (zR) {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                        public final Object invoke() {
                            return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                        public final Object invoke() {
                            return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                        }
                    };
                    composerD.I(objO);
                }
                p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0Var = (p0) objO2;
                boolean zR11114 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
                i27 = i14 & 14;
                if (i27 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zR11114 | z11;
                objO3 = composerD.O();
                if (z12) {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                        public final Object invoke() {
                            return Function0.D(mcVarT, p0Var, function0);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                        public final Object invoke() {
                            return Function0.D(mcVarT, p0Var, function0);
                        }
                    };
                    composerD.I(objO3);
                }
                kotlin.jvm.functions.Function0 function1117 = (kotlin.jvm.functions.Function0) objO3;
                boolean zR11115 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
                if (i27 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zR11115 | z13;
                objO4 = composerD.O();
                if (z14) {
                    objO4 = new Function1() { // from class: g1.t8
                        public final Object invoke(Object obj) {
                            return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.t8
                        public final Object invoke(Object obj) {
                            return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                        }
                    };
                    composerD.I(objO4);
                }
                Function1 function1118 = (Function1) objO4;
                objO5 = composerD.O();
                if (objO5 == companion.a()) {
                    objO5 = z.c.b(0.0f, 0.0f, 2, null);
                    composerD.I(objO5);
                }
                bVar = (z.b) objO5;
                boolean zR11116 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
                if (i27 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zR11116;
                objO6 = composerD.O();
                if (z16) {
                    objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                        public final Object invoke() {
                            return Function0.A(mcVarT, p0Var, bVar, function0);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                        public final Object invoke() {
                            return Function0.A(mcVarT, p0Var, bVar, function0);
                        }
                    };
                    composerD.I(objO6);
                }
                androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function1117, mcVarT, j9Var3, bVar, p0Var, function1118, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
                composer2 = composerD;
                if (mcVarT.j()) {
                    composer2.v(748459762);
                    if (i26 <= 256) {
                    }
                    objO7 = composer2.O();
                    if (z17) {
                        objO7 = new f(mcVarT, null);
                        composer2.I(objO7);
                    } else {
                        objO7 = new f(mcVarT, null);
                        composer2.I(objO7);
                    }
                    p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                    composer2.t();
                } else {
                    composer2.v(748521266);
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                mcVar2 = mcVarT;
                j11 = j15;
                j9Var2 = j9Var3;
                modifier3 = modifier4;
                f9 = f11;
                z9 = z10;
                x1Var2 = x1Var3;
                j9 = j13;
                j10 = j14;
                f10 = f12;
                function6 = function9;
                function5 = function8;
            } else {
                composer2 = composerD;
                composer2.r();
                j9 = j6;
                function5 = function3;
                j9Var2 = j9Var;
                f9 = f8;
                z9 = z7;
                modifier3 = modifier2;
                mcVar2 = mcVarT;
                x1Var2 = x1VarH;
                j10 = j7;
                f10 = f7;
                j11 = j8;
                function6 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.v8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i23 |= 3072;
        if ((i14 & 306783379) == 306783378) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (composerD.g(z8, i14 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i8 & 4) != 0) {
                    i14 &= -897;
                    mcVarT = T(false, null, composerD, 0, 3);
                }
                if (i10 != 0) {
                    fK = n0.f14093a.k();
                } else {
                    fK = f8;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if ((i8 & 32) != 0) {
                    i14 &= -458753;
                    x1VarH = n0.f14093a.h(composerD, 6);
                }
                if ((i8 & 64) != 0) {
                    jF = n0.f14093a.f(composerD, 6);
                    i14 &= -3670017;
                } else {
                    jF = j6;
                }
                if ((i8 & 128) != 0) {
                    jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                    i14 &= -29360129;
                } else {
                    jG = j7;
                }
                if (i15 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f7;
                }
                if ((i8 & 512) != 0) {
                    j12 = n0.f14093a.j(composerD, 6);
                    i14 &= -1879048193;
                } else {
                    j12 = j8;
                }
                if (i17 != 0) {
                    function2A = f2.f13201a.a();
                } else {
                    function2A = function2;
                }
                if ((i8 & 2048) != 0) {
                    function7 = a.f12641a;
                    i23 &= -113;
                } else {
                    function7 = function3;
                }
                i25 = i23;
                if (i21 != 0) {
                    f11 = fK;
                    j9Var3 = new j9(false, false, 3, null);
                    f12 = fH;
                    function8 = function7;
                    j13 = jF;
                    z10 = z7;
                    modifier4 = modifier2;
                    x1Var3 = x1VarH;
                    function9 = function2A;
                    j14 = jG;
                    j15 = j12;
                    i23 = i25;
                } else {
                    f11 = fK;
                    j9Var3 = j9Var;
                    f12 = fH;
                    function8 = function7;
                    j13 = jF;
                    z10 = z7;
                    modifier4 = modifier2;
                    x1Var3 = x1VarH;
                    function9 = function2A;
                    j14 = jG;
                    j15 = j12;
                }
            } else {
                if (i32 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i8 & 4) != 0) {
                    i14 &= -897;
                    mcVarT = T(false, null, composerD, 0, 3);
                }
                if (i10 != 0) {
                    fK = n0.f14093a.k();
                } else {
                    fK = f8;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if ((i8 & 32) != 0) {
                    i14 &= -458753;
                    x1VarH = n0.f14093a.h(composerD, 6);
                }
                if ((i8 & 64) != 0) {
                    jF = n0.f14093a.f(composerD, 6);
                    i14 &= -3670017;
                } else {
                    jF = j6;
                }
                if ((i8 & 128) != 0) {
                    jG = d2.g(jF, composerD, (i14 >> 18) & 14);
                    i14 &= -29360129;
                } else {
                    jG = j7;
                }
                if (i15 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f7;
                }
                if ((i8 & 512) != 0) {
                    j12 = n0.f14093a.j(composerD, 6);
                    i14 &= -1879048193;
                } else {
                    j12 = j8;
                }
                if (i17 != 0) {
                    function2A = f2.f13201a.a();
                } else {
                    function2A = function2;
                }
                if ((i8 & 2048) != 0) {
                    function7 = a.f12641a;
                    i23 &= -113;
                } else {
                    function7 = function3;
                }
                i25 = i23;
                if (i21 != 0) {
                    f11 = fK;
                    j9Var3 = new j9(false, false, 3, null);
                    f12 = fH;
                    function8 = function7;
                    j13 = jF;
                    z10 = z7;
                    modifier4 = modifier2;
                    x1Var3 = x1VarH;
                    function9 = function2A;
                    j14 = jG;
                    j15 = j12;
                    i23 = i25;
                } else {
                    f11 = fK;
                    j9Var3 = j9Var;
                    f12 = fH;
                    function8 = function7;
                    j13 = jF;
                    z10 = z7;
                    modifier4 = modifier2;
                    x1Var3 = x1VarH;
                    function9 = function2A;
                    j14 = jG;
                    j15 = j12;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1904798512, i14, i23, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
            }
            a0 a0Var16 = a0.DefaultSpatial;
            h0VarB = n9.b(a0Var16, composerD, 6);
            h0VarB2 = n9.b(a0Var16, composerD, 6);
            h0VarB3 = n9.b(a0.FastEffects, composerD, 6);
            i26 = (i14 & 896) ^ 384;
            zR = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(h0VarB2) | composerD.R(h0VarB3) | composerD.R(h0VarB);
            objO = composerD.O();
            if (zR) {
                objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                    public final Object invoke() {
                        return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new kotlin.jvm.functions.Function0() { // from class: g1.r8
                    public final Object invoke() {
                        return Function0.z(mcVarT, h0VarB2, h0VarB3, h0VarB);
                    }
                };
                composerD.I(objO);
            }
            p008k1.Function0.i((kotlin.jvm.functions.Function0) objO, composerD, 0);
            objO2 = composerD.O();
            companion = Composer.INSTANCE;
            if (objO2 == companion.a()) {
                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO2);
            }
            p0Var = (p0) objO2;
            boolean zR11117 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var);
            i27 = i14 & 14;
            if (i27 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zR11117 | z11;
            objO3 = composerD.O();
            if (z12) {
                objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                    public final Object invoke() {
                        return Function0.D(mcVarT, p0Var, function0);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new kotlin.jvm.functions.Function0() { // from class: g1.s8
                    public final Object invoke() {
                        return Function0.D(mcVarT, p0Var, function0);
                    }
                };
                composerD.I(objO3);
            }
            kotlin.jvm.functions.Function0 function1119 = (kotlin.jvm.functions.Function0) objO3;
            boolean zR11118 = composerD.R(p0Var) | ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256);
            if (i27 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zR11118 | z13;
            objO4 = composerD.O();
            if (z14) {
                objO4 = new Function1() { // from class: g1.t8
                    public final Object invoke(Object obj) {
                        return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: g1.t8
                    public final Object invoke(Object obj) {
                        return Function0.F(p0Var, mcVarT, function0, ((Float) obj).floatValue());
                    }
                };
                composerD.I(objO4);
            }
            Function1 function11110 = (Function1) objO4;
            objO5 = composerD.O();
            if (objO5 == companion.a()) {
                objO5 = z.c.b(0.0f, 0.0f, 2, null);
                composerD.I(objO5);
            }
            bVar = (z.b) objO5;
            boolean zR11119 = ((i26 <= 256 && composerD.changed(mcVarT)) || (i14 & 384) == 256) | composerD.R(p0Var) | composerD.R(bVar);
            if (i27 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z15 | zR11119;
            objO6 = composerD.O();
            if (z16) {
                objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                    public final Object invoke() {
                        return Function0.A(mcVarT, p0Var, bVar, function0);
                    }
                };
                composerD.I(objO6);
            } else {
                objO6 = new kotlin.jvm.functions.Function0() { // from class: g1.u8
                    public final Object invoke() {
                        return Function0.A(mcVarT, p0Var, bVar, function0);
                    }
                };
                composerD.I(objO6);
            }
            androidx.compose.material3.m.e((kotlin.jvm.functions.Function0) objO6, j14, j9Var3, bVar, s1.v.e(1010026864, true, new e(j15, function1119, mcVarT, j9Var3, bVar, p0Var, function11110, modifier4, f11, z10, x1Var3, j13, j14, f12, function9, function8, function4), composerD, 54), composerD, (i23 & 896) | ((i14 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (z.b.f24050m << 9));
            composer2 = composerD;
            if (mcVarT.j()) {
                composer2.v(748459762);
                if (i26 <= 256) {
                }
                objO7 = composer2.O();
                if (z17) {
                    objO7 = new f(mcVarT, null);
                    composer2.I(objO7);
                } else {
                    objO7 = new f(mcVarT, null);
                    composer2.I(objO7);
                }
                p008k1.Function0.g(mcVarT, (Function2) objO7, composer2, (i14 >> 6) & 14);
                composer2.t();
            } else {
                composer2.v(748521266);
                composer2.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            mcVar2 = mcVarT;
            j11 = j15;
            j9Var2 = j9Var3;
            modifier3 = modifier4;
            f9 = f11;
            z9 = z10;
            x1Var2 = x1Var3;
            j9 = j13;
            j10 = j14;
            f10 = f12;
            function6 = function9;
            function5 = function8;
        } else {
            composer2 = composerD;
            composer2.r();
            j9 = j6;
            function5 = function3;
            j9Var2 = j9Var;
            f9 = f8;
            z9 = z7;
            modifier3 = modifier2;
            mcVar2 = mcVarT;
            x1Var2 = x1VarH;
            j10 = j7;
            f10 = f7;
            j11 = j8;
            function6 = function2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.v8
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.C(function0, modifier3, mcVar2, f9, z9, x1Var2, j9, j10, f10, j11, function6, function5, j9Var2, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final void t(final androidx.compose.foundation.layout.u uVar, final z.b<Float, o> bVar, final p0 p0Var, final kotlin.jvm.functions.Function0<Unit> function0, final Function1<? super Float, Unit> function1, Modifier modifier, mc mcVar, float f6, boolean z6, x1 x1Var, long j6, long j7, float f7, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, ? extends s3> function3, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        p0 p0Var2;
        int i10;
        int i11;
        int i12;
        int i13;
        Modifier modifier2;
        int i14;
        final mc mcVarT;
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
        boolean z7;
        final boolean z8;
        final long j9;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        final float f8;
        final mc mcVar2;
        final Modifier modifier3;
        Composer composer2;
        final x1 x1Var2;
        final long j10;
        final float f9;
        final Function2<? super Composer, ? super Integer, ? extends s3> function6;
        d3 d3VarF;
        int i28;
        boolean z9;
        x1 x1VarH;
        long jF;
        long jG;
        float fG;
        Function2<? super Composer, ? super Integer, Unit> function2B;
        int i29;
        Modifier modifier4;
        float f10;
        int i30;
        long j11;
        x1 x1Var3;
        Function2<? super Composer, ? super Integer, ? extends s3> function7;
        final String strB;
        Modifier modifierB;
        int i31;
        long j12;
        boolean z10;
        Object objO;
        boolean z11;
        boolean z12;
        Object objO2;
        boolean zChanged;
        Object objO3;
        boolean z13;
        boolean z14;
        Object objO4;
        boolean z15;
        Object objO5;
        int i32;
        int i33;
        Composer composerD = composer.D(-37400432);
        if ((Integer.MIN_VALUE & i8) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.changed(uVar) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 1) != 0) {
            i9 |= 48;
        } else if ((i6 & 48) == 0) {
            i9 |= (i6 & 64) == 0 ? composerD.changed(bVar) : composerD.R(bVar) ? 32 : 16;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 384) == 0) {
                p0Var2 = p0Var;
                i9 |= composerD.R(p0Var2) ? 256 : 128;
            }
            if ((i8 & 4) != 0) {
                if ((i6 & 3072) == 0) {
                    if (composerD.R(function0)) {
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
                    if (composerD.R(function1)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                i13 = i8 & 16;
                if (i13 != 0) {
                    i9 |= 196608;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    if ((i6 & 196608) == 0) {
                        if (composerD.changed(modifier2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                }
                if ((i6 & 1572864) == 0) {
                    mcVarT = mcVar;
                    if ((i8 & 32) == 0 || !composerD.changed(mcVarT)) {
                        i33 = 524288;
                    } else {
                        i33 = 1048576;
                    }
                    i9 |= i33;
                } else {
                    mcVarT = mcVar;
                }
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 12582912;
                    fK = f6;
                } else {
                    fK = f6;
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(fK)) {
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
                    if (composerD.w(z6)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i9 |= i18;
                }
                if ((i6 & 805306368) != 0) {
                    i9 |= ((i8 & 256) == 0 || !composerD.changed(x1Var)) ? 268435456 : 536870912;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 512) == 0) {
                        i19 = i9;
                        int i34 = composerD.A(j6) ? 4 : 2;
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
                    if ((i8 & 1024) == 0 || !composerD.A(j8)) {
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
                    if (composerD.x(f7)) {
                        i24 = 256;
                    } else {
                        i24 = 128;
                    }
                    i23 = i21 | i24;
                } else {
                    i23 = i21;
                }
                i25 = i8 & 4096;
                if (i25 != 0) {
                    i27 = i23 | 3072;
                } else {
                    i26 = i23;
                    if ((i7 & 3072) == 0) {
                        i27 = i26 | (composerD.R(function2) ? 2048 : 1024);
                    } else {
                        i27 = i26;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 8192) == 0 && composerD.R(function3)) {
                        i11 = 16384;
                    }
                    i27 |= i11;
                }
                if ((i8 & 16384) != 0) {
                    if ((i7 & 196608) == 0) {
                        i27 |= composerD.R(function4) ? 131072 : 65536;
                    }
                    if ((i19 & 306783379) == 306783378 || (i27 & 74899) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerD.g(z7, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i8 & 32) != 0) {
                                mcVarT = T(false, null, composerD, 0, 3);
                                i28 = i19 & (-3670017);
                            }
                            if (i15 != 0) {
                                i28 = i19;
                                fK = n0.f14093a.k();
                            }
                            if (i17 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if ((i8 & 256) != 0) {
                                x1VarH = n0.f14093a.h(composerD, 6);
                                i28 &= -1879048193;
                            } else {
                                x1VarH = x1Var;
                            }
                            if ((i8 & 512) != 0) {
                                i27 &= -15;
                                jF = n0.f14093a.f(composerD, 6);
                            } else {
                                jF = j6;
                            }
                            if ((i8 & 1024) != 0) {
                                jG = d2.g(jF, composerD, i27 & 14);
                                i27 &= -113;
                            } else {
                                jG = j7;
                            }
                            if (i22 != 0) {
                                fG = n0.f14093a.g();
                            } else {
                                fG = f7;
                            }
                            if (i25 != 0) {
                                function2B = f2.f13201a.b();
                            } else {
                                function2B = function2;
                            }
                            if ((i8 & 8192) != 0) {
                                Modifier modifier5 = modifier2;
                                i29 = i28;
                                modifier4 = modifier5;
                                x1 x1Var4 = x1VarH;
                                function7 = i.f12672a;
                                f10 = fK;
                                j11 = jF;
                                x1Var3 = x1Var4;
                                i30 = i27 & (-57345);
                            } else {
                                Modifier modifier6 = modifier2;
                                i29 = i28;
                                modifier4 = modifier6;
                                f10 = fK;
                                i30 = i27;
                                j11 = jF;
                                x1Var3 = x1VarH;
                                function7 = function3;
                            }
                        } else {
                            composerD.r();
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
                            Modifier modifier7 = modifier2;
                            i29 = i35;
                            modifier4 = modifier7;
                            z9 = z6;
                            fG = f7;
                            function2B = function2;
                            function7 = function3;
                            jG = j8;
                            f10 = fK;
                            i30 = i27;
                            x1Var3 = x1Var;
                            j11 = j6;
                        }
                        composerD.J();
                        float f11 = fG;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                        }
                        a2.Companion companion = a2.INSTANCE;
                        strB = b2.b(a2.a(ra.f14691e), composerD, 0);
                        Modifier modifier8 = modifier4;
                        int i36 = i30;
                        Modifier modifierH = g3.h(g3.y(uVar.k(modifier4, y1.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                        if (z9) {
                            composerD.v(-1582035383);
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            z15 = (((i29 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(mcVarT)) || (i29 & 1572864) == 1048576;
                            objO5 = composerD.O();
                            if (z15 || objO5 == Composer.INSTANCE.a()) {
                                objO5 = hc.f(mcVarT, j1.Vertical, function1);
                                composerD.I(objO5);
                            }
                            modifierB = androidx.compose.ui.input.nestedscroll.a.b(companion2, (p2.a) objO5, null, 2, null);
                            composerD.t();
                        } else {
                            composerD.v(-1582020872);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierThen = modifierH.then(modifierB);
                        x<oc> xVarH = mcVarT.h();
                        j1 j1Var = j1.Vertical;
                        i31 = (i29 & 3670016) ^ 1572864;
                        if (i31 > 1048576 || !composerD.changed(mcVarT)) {
                            j12 = j11;
                            if ((i29 & 1572864) != 1048576) {
                                z10 = false;
                            }
                            objO = composerD.O();
                            if (z10 || objO == Composer.INSTANCE.a()) {
                                objO = new Function2() { // from class: g1.l8
                                    public final Object invoke(Object obj, Object obj2) {
                                        return Function0.u(mcVarT, (r) obj, (b) obj2);
                                    }
                                };
                                composerD.I(objO);
                            }
                            Modifier modifierE = androidx.compose.material3.internal.b.e(modifierThen, xVarH, j1Var, (Function2) objO);
                            v0 draggableState = mcVarT.h().getDraggableState();
                            if (z9 || !mcVarT.p()) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            boolean z16 = mcVarT.h().z();
                            if ((i29 & 57344) == 16384) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            objO2 = composerD.O();
                            if (z12 || objO2 == Composer.INSTANCE.a()) {
                                objO2 = new j(function1, null);
                                composerD.I(objO2);
                            }
                            Modifier modifierI = C0334u0.i(modifierE, draggableState, j1Var, z11, null, z16, null, (Function3) objO2, false, 168, null);
                            zChanged = composerD.changed(strB);
                            objO3 = composerD.O();
                            if (zChanged || objO3 == Composer.INSTANCE.a()) {
                                objO3 = new Function1() { // from class: g1.m8
                                    public final Object invoke(Object obj) {
                                        return Function0.w(strB, (f0) obj);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            Modifier modifierD = x3.d(u.f(modifierI, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
                            boolean z17 = (i31 <= 1048576 && composerD.changed(mcVarT)) || (i29 & 1572864) == 1048576;
                            if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32 || ((i29 & 64) != 0 && composerD.R(bVar))) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            z14 = z17 | z13;
                            objO4 = composerD.O();
                            if (z14 || objO4 == Composer.INSTANCE.a()) {
                                objO4 = new Function1() { // from class: g1.n8
                                    public final Object invoke(Object obj) {
                                        return Function0.x(mcVarT, bVar, (x0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            mc mcVar3 = mcVarT;
                            boolean z18 = z9;
                            Function2<? super Composer, ? super Integer, ? extends s3> function8 = function7;
                            Function2<? super Composer, ? super Integer, Unit> function9 = function2B;
                            int i37 = i36 << 6;
                            x1 x1Var5 = x1Var3;
                            long j13 = jG;
                            pd.c(q0.e(w0.a(modifierD, (Function1) objO4), mcVarT), x1Var5, j12, j13, f11, 0.0f, null, s1.v.e(728743275, true, new k(function8, bVar, mcVar3, function9, function4, function0, p0Var2, z18), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i37 & 896) | (i37 & 7168) | (57344 & i37), 96);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            z8 = z18;
                            mcVar2 = mcVar3;
                            function5 = function9;
                            x1Var2 = x1Var5;
                            f9 = f11;
                            composer2 = composerD;
                            f8 = f10;
                            function6 = function8;
                            j9 = j13;
                            modifier3 = modifier8;
                            j10 = j12;
                        } else {
                            j12 = j11;
                        }
                        z10 = true;
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function2() { // from class: g1.l8
                                public final Object invoke(Object obj, Object obj2) {
                                    return Function0.u(mcVarT, (r) obj, (b) obj2);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function2() { // from class: g1.l8
                                public final Object invoke(Object obj, Object obj2) {
                                    return Function0.u(mcVarT, (r) obj, (b) obj2);
                                }
                            };
                            composerD.I(objO);
                        }
                        Modifier modifierE2 = androidx.compose.material3.internal.b.e(modifierThen, xVarH, j1Var, (Function2) objO);
                        v0 draggableState2 = mcVarT.h().getDraggableState();
                        if (z9) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        boolean z19 = mcVarT.h().z();
                        if ((i29 & 57344) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objO2 = composerD.O();
                        if (z12) {
                            objO2 = new j(function1, null);
                            composerD.I(objO2);
                        } else {
                            objO2 = new j(function1, null);
                            composerD.I(objO2);
                        }
                        Modifier modifierI2 = C0334u0.i(modifierE2, draggableState2, j1Var, z11, null, z19, null, (Function3) objO2, false, 168, null);
                        zChanged = composerD.changed(strB);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = new Function1() { // from class: g1.m8
                                public final Object invoke(Object obj) {
                                    return Function0.w(strB, (f0) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: g1.m8
                                public final Object invoke(Object obj) {
                                    return Function0.w(strB, (f0) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        Modifier modifierD2 = x3.d(u.f(modifierI2, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
                        if (i31 <= 1048576) {
                        }
                        if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        z14 = z17 | z13;
                        objO4 = composerD.O();
                        if (z14) {
                            objO4 = new Function1() { // from class: g1.n8
                                public final Object invoke(Object obj) {
                                    return Function0.x(mcVarT, bVar, (x0) obj);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.n8
                                public final Object invoke(Object obj) {
                                    return Function0.x(mcVarT, bVar, (x0) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        mc mcVar4 = mcVarT;
                        boolean z110 = z9;
                        Function2<? super Composer, ? super Integer, ? extends s3> function10 = function7;
                        Function2<? super Composer, ? super Integer, Unit> function11 = function2B;
                        int i38 = i36 << 6;
                        x1 x1Var6 = x1Var3;
                        long j14 = jG;
                        pd.c(q0.e(w0.a(modifierD2, (Function1) objO4), mcVarT), x1Var6, j12, j14, f11, 0.0f, null, s1.v.e(728743275, true, new k(function10, bVar, mcVar4, function11, function4, function0, p0Var2, z110), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i38 & 896) | (i38 & 7168) | (57344 & i38), 96);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z8 = z110;
                        mcVar2 = mcVar4;
                        function5 = function11;
                        x1Var2 = x1Var6;
                        f9 = f11;
                        composer2 = composerD;
                        f8 = f10;
                        function6 = function10;
                        j9 = j14;
                        modifier3 = modifier8;
                        j10 = j12;
                    } else {
                        composerD.r();
                        z8 = z6;
                        j9 = j7;
                        function5 = function2;
                        f8 = fK;
                        mcVar2 = mcVarT;
                        modifier3 = modifier2;
                        composer2 = composerD;
                        x1Var2 = x1Var;
                        j10 = j6;
                        f9 = f7;
                        function6 = function3;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.o8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.y(uVar, bVar, p0Var, function0, function1, modifier3, mcVar2, f8, z8, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 |= 196608;
                if ((i19 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerD.g(z7, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            mcVarT = T(false, null, composerD, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = n0.f14093a.k();
                        }
                        if (i17 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = n0.f14093a.h(composerD, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = n0.f14093a.f(composerD, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = d2.g(jF, composerD, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = n0.f14093a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = f2.f13201a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            Modifier modifier9 = modifier2;
                            i29 = i28;
                            modifier4 = modifier9;
                            x1 x1Var7 = x1VarH;
                            function7 = i.f12672a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var7;
                            i30 = i27 & (-57345);
                        } else {
                            Modifier modifier10 = modifier2;
                            i29 = i28;
                            modifier4 = modifier10;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            mcVarT = T(false, null, composerD, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = n0.f14093a.k();
                        }
                        if (i17 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = n0.f14093a.h(composerD, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = n0.f14093a.f(composerD, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = d2.g(jF, composerD, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = n0.f14093a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = f2.f13201a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            Modifier modifier11 = modifier2;
                            i29 = i28;
                            modifier4 = modifier11;
                            x1 x1Var8 = x1VarH;
                            function7 = i.f12672a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var8;
                            i30 = i27 & (-57345);
                        } else {
                            Modifier modifier12 = modifier2;
                            i29 = i28;
                            modifier4 = modifier12;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    }
                    composerD.J();
                    float f12 = fG;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                    }
                    a2.Companion companion3 = a2.INSTANCE;
                    strB = b2.b(a2.a(ra.f14691e), composerD, 0);
                    Modifier modifier13 = modifier4;
                    int i39 = i30;
                    Modifier modifierH2 = g3.h(g3.y(uVar.k(modifier4, y1.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                    if (z9) {
                        composerD.v(-1582035383);
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                        }
                        objO5 = composerD.O();
                        if (z15) {
                            objO5 = hc.f(mcVarT, j1.Vertical, function1);
                            composerD.I(objO5);
                        } else {
                            objO5 = hc.f(mcVarT, j1.Vertical, function1);
                            composerD.I(objO5);
                        }
                        modifierB = androidx.compose.ui.input.nestedscroll.a.b(companion4, (p2.a) objO5, null, 2, null);
                        composerD.t();
                    } else {
                        composerD.v(-1582020872);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierThen2 = modifierH2.then(modifierB);
                    x<oc> xVarH2 = mcVarT.h();
                    j1 j1Var2 = j1.Vertical;
                    i31 = (i29 & 3670016) ^ 1572864;
                    if (i31 > 1048576) {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function2() { // from class: g1.l8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.u(mcVarT, (r) obj, (b) obj2);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function2() { // from class: g1.l8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.u(mcVarT, (r) obj, (b) obj2);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierE3 = androidx.compose.material3.internal.b.e(modifierThen2, xVarH2, j1Var2, (Function2) objO);
                    v0 draggableState3 = mcVarT.h().getDraggableState();
                    if (z9) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    boolean z111 = mcVarT.h().z();
                    if ((i29 & 57344) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composerD.O();
                    if (z12) {
                        objO2 = new j(function1, null);
                        composerD.I(objO2);
                    } else {
                        objO2 = new j(function1, null);
                        composerD.I(objO2);
                    }
                    Modifier modifierI3 = C0334u0.i(modifierE3, draggableState3, j1Var2, z11, null, z111, null, (Function3) objO2, false, 168, null);
                    zChanged = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.m8
                            public final Object invoke(Object obj) {
                                return Function0.w(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.m8
                            public final Object invoke(Object obj) {
                                return Function0.w(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierD3 = x3.d(u.f(modifierI3, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
                    if (i31 <= 1048576) {
                    }
                    if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    z14 = z17 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.n8
                            public final Object invoke(Object obj) {
                                return Function0.x(mcVarT, bVar, (x0) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.n8
                            public final Object invoke(Object obj) {
                                return Function0.x(mcVarT, bVar, (x0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    mc mcVar5 = mcVarT;
                    boolean z112 = z9;
                    Function2<? super Composer, ? super Integer, ? extends s3> function12 = function7;
                    Function2<? super Composer, ? super Integer, Unit> function13 = function2B;
                    int i310 = i39 << 6;
                    x1 x1Var9 = x1Var3;
                    long j15 = jG;
                    pd.c(q0.e(w0.a(modifierD3, (Function1) objO4), mcVarT), x1Var9, j12, j15, f12, 0.0f, null, s1.v.e(728743275, true, new k(function12, bVar, mcVar5, function13, function4, function0, p0Var2, z112), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i310 & 896) | (i310 & 7168) | (57344 & i310), 96);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z8 = z112;
                    mcVar2 = mcVar5;
                    function5 = function13;
                    x1Var2 = x1Var9;
                    f9 = f12;
                    composer2 = composerD;
                    f8 = f10;
                    function6 = function12;
                    j9 = j15;
                    modifier3 = modifier13;
                    j10 = j12;
                } else {
                    composerD.r();
                    z8 = z6;
                    j9 = j7;
                    function5 = function2;
                    f8 = fK;
                    mcVar2 = mcVarT;
                    modifier3 = modifier2;
                    composer2 = composerD;
                    x1Var2 = x1Var;
                    j10 = j6;
                    f9 = f7;
                    function6 = function3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.o8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.y(uVar, bVar, p0Var, function0, function1, modifier3, mcVar2, f8, z8, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            i11 = 8192;
            if ((i8 & 8) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.R(function1)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            i13 = i8 & 16;
            if (i13 != 0) {
                i9 |= 196608;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i6 & 196608) == 0) {
                    if (composerD.changed(modifier2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 1572864) == 0) {
                mcVarT = mcVar;
                if ((i8 & 32) == 0) {
                    i33 = 524288;
                } else {
                    i33 = 524288;
                }
                i9 |= i33;
            } else {
                mcVarT = mcVar;
            }
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 12582912;
                fK = f6;
            } else {
                fK = f6;
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(fK)) {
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
                if (composerD.w(z6)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i9 |= i18;
            }
            if ((i6 & 805306368) != 0) {
                i9 |= ((i8 & 256) == 0 || !composerD.changed(x1Var)) ? 268435456 : 536870912;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 512) == 0) {
                    i19 = i9;
                    if (composerD.A(j6)) {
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
                if (composerD.x(f7)) {
                    i24 = 256;
                } else {
                    i24 = 128;
                }
                i23 = i21 | i24;
            } else {
                i23 = i21;
            }
            i25 = i8 & 4096;
            if (i25 != 0) {
                i27 = i23 | 3072;
            } else {
                i26 = i23;
                if ((i7 & 3072) == 0) {
                    i27 = i26 | (composerD.R(function2) ? 2048 : 1024);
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
                    i27 |= composerD.R(function4) ? 131072 : 65536;
                }
                if ((i19 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerD.g(z7, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            mcVarT = T(false, null, composerD, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = n0.f14093a.k();
                        }
                        if (i17 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = n0.f14093a.h(composerD, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = n0.f14093a.f(composerD, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = d2.g(jF, composerD, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = n0.f14093a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = f2.f13201a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            Modifier modifier14 = modifier2;
                            i29 = i28;
                            modifier4 = modifier14;
                            x1 x1Var10 = x1VarH;
                            function7 = i.f12672a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var10;
                            i30 = i27 & (-57345);
                        } else {
                            Modifier modifier15 = modifier2;
                            i29 = i28;
                            modifier4 = modifier15;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            mcVarT = T(false, null, composerD, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = n0.f14093a.k();
                        }
                        if (i17 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = n0.f14093a.h(composerD, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = n0.f14093a.f(composerD, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = d2.g(jF, composerD, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = n0.f14093a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = f2.f13201a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            Modifier modifier16 = modifier2;
                            i29 = i28;
                            modifier4 = modifier16;
                            x1 x1Var11 = x1VarH;
                            function7 = i.f12672a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var11;
                            i30 = i27 & (-57345);
                        } else {
                            Modifier modifier17 = modifier2;
                            i29 = i28;
                            modifier4 = modifier17;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    }
                    composerD.J();
                    float f13 = fG;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                    }
                    a2.Companion companion5 = a2.INSTANCE;
                    strB = b2.b(a2.a(ra.f14691e), composerD, 0);
                    Modifier modifier18 = modifier4;
                    int i311 = i30;
                    Modifier modifierH3 = g3.h(g3.y(uVar.k(modifier4, y1.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                    if (z9) {
                        composerD.v(-1582035383);
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                        }
                        objO5 = composerD.O();
                        if (z15) {
                            objO5 = hc.f(mcVarT, j1.Vertical, function1);
                            composerD.I(objO5);
                        } else {
                            objO5 = hc.f(mcVarT, j1.Vertical, function1);
                            composerD.I(objO5);
                        }
                        modifierB = androidx.compose.ui.input.nestedscroll.a.b(companion6, (p2.a) objO5, null, 2, null);
                        composerD.t();
                    } else {
                        composerD.v(-1582020872);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierThen3 = modifierH3.then(modifierB);
                    x<oc> xVarH3 = mcVarT.h();
                    j1 j1Var3 = j1.Vertical;
                    i31 = (i29 & 3670016) ^ 1572864;
                    if (i31 > 1048576) {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function2() { // from class: g1.l8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.u(mcVarT, (r) obj, (b) obj2);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function2() { // from class: g1.l8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.u(mcVarT, (r) obj, (b) obj2);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierE4 = androidx.compose.material3.internal.b.e(modifierThen3, xVarH3, j1Var3, (Function2) objO);
                    v0 draggableState4 = mcVarT.h().getDraggableState();
                    if (z9) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    boolean z113 = mcVarT.h().z();
                    if ((i29 & 57344) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composerD.O();
                    if (z12) {
                        objO2 = new j(function1, null);
                        composerD.I(objO2);
                    } else {
                        objO2 = new j(function1, null);
                        composerD.I(objO2);
                    }
                    Modifier modifierI4 = C0334u0.i(modifierE4, draggableState4, j1Var3, z11, null, z113, null, (Function3) objO2, false, 168, null);
                    zChanged = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.m8
                            public final Object invoke(Object obj) {
                                return Function0.w(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.m8
                            public final Object invoke(Object obj) {
                                return Function0.w(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierD4 = x3.d(u.f(modifierI4, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
                    if (i31 <= 1048576) {
                    }
                    if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    z14 = z17 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.n8
                            public final Object invoke(Object obj) {
                                return Function0.x(mcVarT, bVar, (x0) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.n8
                            public final Object invoke(Object obj) {
                                return Function0.x(mcVarT, bVar, (x0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    mc mcVar6 = mcVarT;
                    boolean z114 = z9;
                    Function2<? super Composer, ? super Integer, ? extends s3> function14 = function7;
                    Function2<? super Composer, ? super Integer, Unit> function15 = function2B;
                    int i312 = i311 << 6;
                    x1 x1Var12 = x1Var3;
                    long j16 = jG;
                    pd.c(q0.e(w0.a(modifierD4, (Function1) objO4), mcVarT), x1Var12, j12, j16, f13, 0.0f, null, s1.v.e(728743275, true, new k(function14, bVar, mcVar6, function15, function4, function0, p0Var2, z114), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i312 & 896) | (i312 & 7168) | (57344 & i312), 96);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z8 = z114;
                    mcVar2 = mcVar6;
                    function5 = function15;
                    x1Var2 = x1Var12;
                    f9 = f13;
                    composer2 = composerD;
                    f8 = f10;
                    function6 = function14;
                    j9 = j16;
                    modifier3 = modifier18;
                    j10 = j12;
                } else {
                    composerD.r();
                    z8 = z6;
                    j9 = j7;
                    function5 = function2;
                    f8 = fK;
                    mcVar2 = mcVarT;
                    modifier3 = modifier2;
                    composer2 = composerD;
                    x1Var2 = x1Var;
                    j10 = j6;
                    f9 = f7;
                    function6 = function3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.o8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.y(uVar, bVar, p0Var, function0, function1, modifier3, mcVar2, f8, z8, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 196608;
            if ((i19 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerD.g(z7, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        mcVarT = T(false, null, composerD, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = n0.f14093a.k();
                    }
                    if (i17 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = n0.f14093a.h(composerD, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = n0.f14093a.f(composerD, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = d2.g(jF, composerD, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = n0.f14093a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = f2.f13201a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        Modifier modifier19 = modifier2;
                        i29 = i28;
                        modifier4 = modifier19;
                        x1 x1Var13 = x1VarH;
                        function7 = i.f12672a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var13;
                        i30 = i27 & (-57345);
                    } else {
                        Modifier modifier110 = modifier2;
                        i29 = i28;
                        modifier4 = modifier110;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        mcVarT = T(false, null, composerD, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = n0.f14093a.k();
                    }
                    if (i17 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = n0.f14093a.h(composerD, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = n0.f14093a.f(composerD, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = d2.g(jF, composerD, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = n0.f14093a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = f2.f13201a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        Modifier modifier111 = modifier2;
                        i29 = i28;
                        modifier4 = modifier111;
                        x1 x1Var14 = x1VarH;
                        function7 = i.f12672a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var14;
                        i30 = i27 & (-57345);
                    } else {
                        Modifier modifier112 = modifier2;
                        i29 = i28;
                        modifier4 = modifier112;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                }
                composerD.J();
                float f14 = fG;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                }
                a2.Companion companion7 = a2.INSTANCE;
                strB = b2.b(a2.a(ra.f14691e), composerD, 0);
                Modifier modifier113 = modifier4;
                int i313 = i30;
                Modifier modifierH4 = g3.h(g3.y(uVar.k(modifier4, y1.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                if (z9) {
                    composerD.v(-1582035383);
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                    }
                    objO5 = composerD.O();
                    if (z15) {
                        objO5 = hc.f(mcVarT, j1.Vertical, function1);
                        composerD.I(objO5);
                    } else {
                        objO5 = hc.f(mcVarT, j1.Vertical, function1);
                        composerD.I(objO5);
                    }
                    modifierB = androidx.compose.ui.input.nestedscroll.a.b(companion8, (p2.a) objO5, null, 2, null);
                    composerD.t();
                } else {
                    composerD.v(-1582020872);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                Modifier modifierThen4 = modifierH4.then(modifierB);
                x<oc> xVarH4 = mcVarT.h();
                j1 j1Var4 = j1.Vertical;
                i31 = (i29 & 3670016) ^ 1572864;
                if (i31 > 1048576) {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                objO = composerD.O();
                if (z10) {
                    objO = new Function2() { // from class: g1.l8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.u(mcVarT, (r) obj, (b) obj2);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function2() { // from class: g1.l8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.u(mcVarT, (r) obj, (b) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE5 = androidx.compose.material3.internal.b.e(modifierThen4, xVarH4, j1Var4, (Function2) objO);
                v0 draggableState5 = mcVarT.h().getDraggableState();
                if (z9) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                boolean z115 = mcVarT.h().z();
                if ((i29 & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO2 = composerD.O();
                if (z12) {
                    objO2 = new j(function1, null);
                    composerD.I(objO2);
                } else {
                    objO2 = new j(function1, null);
                    composerD.I(objO2);
                }
                Modifier modifierI5 = C0334u0.i(modifierE5, draggableState5, j1Var4, z11, null, z115, null, (Function3) objO2, false, 168, null);
                zChanged = composerD.changed(strB);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.m8
                        public final Object invoke(Object obj) {
                            return Function0.w(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.m8
                        public final Object invoke(Object obj) {
                            return Function0.w(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierD5 = x3.d(u.f(modifierI5, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
                if (i31 <= 1048576) {
                }
                if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                z14 = z17 | z13;
                objO4 = composerD.O();
                if (z14) {
                    objO4 = new Function1() { // from class: g1.n8
                        public final Object invoke(Object obj) {
                            return Function0.x(mcVarT, bVar, (x0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.n8
                        public final Object invoke(Object obj) {
                            return Function0.x(mcVarT, bVar, (x0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                mc mcVar7 = mcVarT;
                boolean z116 = z9;
                Function2<? super Composer, ? super Integer, ? extends s3> function16 = function7;
                Function2<? super Composer, ? super Integer, Unit> function17 = function2B;
                int i314 = i313 << 6;
                x1 x1Var15 = x1Var3;
                long j17 = jG;
                pd.c(q0.e(w0.a(modifierD5, (Function1) objO4), mcVarT), x1Var15, j12, j17, f14, 0.0f, null, s1.v.e(728743275, true, new k(function16, bVar, mcVar7, function17, function4, function0, p0Var2, z116), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i314 & 896) | (i314 & 7168) | (57344 & i314), 96);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z8 = z116;
                mcVar2 = mcVar7;
                function5 = function17;
                x1Var2 = x1Var15;
                f9 = f14;
                composer2 = composerD;
                f8 = f10;
                function6 = function16;
                j9 = j17;
                modifier3 = modifier113;
                j10 = j12;
            } else {
                composerD.r();
                z8 = z6;
                j9 = j7;
                function5 = function2;
                f8 = fK;
                mcVar2 = mcVarT;
                modifier3 = modifier2;
                composer2 = composerD;
                x1Var2 = x1Var;
                j10 = j6;
                f9 = f7;
                function6 = function3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.o8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.y(uVar, bVar, p0Var, function0, function1, modifier3, mcVar2, f8, z8, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        p0Var2 = p0Var;
        if ((i8 & 4) != 0) {
            if ((i6 & 3072) == 0) {
                if (composerD.R(function0)) {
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
                if (composerD.R(function1)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            i13 = i8 & 16;
            if (i13 != 0) {
                i9 |= 196608;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i6 & 196608) == 0) {
                    if (composerD.changed(modifier2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 1572864) == 0) {
                mcVarT = mcVar;
                if ((i8 & 32) == 0) {
                    i33 = 524288;
                } else {
                    i33 = 524288;
                }
                i9 |= i33;
            } else {
                mcVarT = mcVar;
            }
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 12582912;
                fK = f6;
            } else {
                fK = f6;
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(fK)) {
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
                if (composerD.w(z6)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i9 |= i18;
            }
            if ((i6 & 805306368) != 0) {
                i9 |= ((i8 & 256) == 0 || !composerD.changed(x1Var)) ? 268435456 : 536870912;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 512) == 0) {
                    i19 = i9;
                    if (composerD.A(j6)) {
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
                if (composerD.x(f7)) {
                    i24 = 256;
                } else {
                    i24 = 128;
                }
                i23 = i21 | i24;
            } else {
                i23 = i21;
            }
            i25 = i8 & 4096;
            if (i25 != 0) {
                i27 = i23 | 3072;
            } else {
                i26 = i23;
                if ((i7 & 3072) == 0) {
                    i27 = i26 | (composerD.R(function2) ? 2048 : 1024);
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
                    i27 |= composerD.R(function4) ? 131072 : 65536;
                }
                if ((i19 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerD.g(z7, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            mcVarT = T(false, null, composerD, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = n0.f14093a.k();
                        }
                        if (i17 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = n0.f14093a.h(composerD, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = n0.f14093a.f(composerD, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = d2.g(jF, composerD, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = n0.f14093a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = f2.f13201a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            Modifier modifier114 = modifier2;
                            i29 = i28;
                            modifier4 = modifier114;
                            x1 x1Var16 = x1VarH;
                            function7 = i.f12672a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var16;
                            i30 = i27 & (-57345);
                        } else {
                            Modifier modifier115 = modifier2;
                            i29 = i28;
                            modifier4 = modifier115;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i8 & 32) != 0) {
                            mcVarT = T(false, null, composerD, 0, 3);
                            i28 = i19 & (-3670017);
                        }
                        if (i15 != 0) {
                            i28 = i19;
                            fK = n0.f14093a.k();
                        }
                        if (i17 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if ((i8 & 256) != 0) {
                            x1VarH = n0.f14093a.h(composerD, 6);
                            i28 &= -1879048193;
                        } else {
                            x1VarH = x1Var;
                        }
                        if ((i8 & 512) != 0) {
                            i27 &= -15;
                            jF = n0.f14093a.f(composerD, 6);
                        } else {
                            jF = j6;
                        }
                        if ((i8 & 1024) != 0) {
                            jG = d2.g(jF, composerD, i27 & 14);
                            i27 &= -113;
                        } else {
                            jG = j7;
                        }
                        if (i22 != 0) {
                            fG = n0.f14093a.g();
                        } else {
                            fG = f7;
                        }
                        if (i25 != 0) {
                            function2B = f2.f13201a.b();
                        } else {
                            function2B = function2;
                        }
                        if ((i8 & 8192) != 0) {
                            Modifier modifier116 = modifier2;
                            i29 = i28;
                            modifier4 = modifier116;
                            x1 x1Var17 = x1VarH;
                            function7 = i.f12672a;
                            f10 = fK;
                            j11 = jF;
                            x1Var3 = x1Var17;
                            i30 = i27 & (-57345);
                        } else {
                            Modifier modifier117 = modifier2;
                            i29 = i28;
                            modifier4 = modifier117;
                            f10 = fK;
                            i30 = i27;
                            j11 = jF;
                            x1Var3 = x1VarH;
                            function7 = function3;
                        }
                    }
                    composerD.J();
                    float f15 = fG;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                    }
                    a2.Companion companion9 = a2.INSTANCE;
                    strB = b2.b(a2.a(ra.f14691e), composerD, 0);
                    Modifier modifier118 = modifier4;
                    int i315 = i30;
                    Modifier modifierH5 = g3.h(g3.y(uVar.k(modifier4, y1.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                    if (z9) {
                        composerD.v(-1582035383);
                        Modifier.Companion companion10 = Modifier.INSTANCE;
                        if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                        }
                        objO5 = composerD.O();
                        if (z15) {
                            objO5 = hc.f(mcVarT, j1.Vertical, function1);
                            composerD.I(objO5);
                        } else {
                            objO5 = hc.f(mcVarT, j1.Vertical, function1);
                            composerD.I(objO5);
                        }
                        modifierB = androidx.compose.ui.input.nestedscroll.a.b(companion10, (p2.a) objO5, null, 2, null);
                        composerD.t();
                    } else {
                        composerD.v(-1582020872);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierThen5 = modifierH5.then(modifierB);
                    x<oc> xVarH5 = mcVarT.h();
                    j1 j1Var5 = j1.Vertical;
                    i31 = (i29 & 3670016) ^ 1572864;
                    if (i31 > 1048576) {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        j12 = j11;
                        if ((i29 & 1572864) != 1048576) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function2() { // from class: g1.l8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.u(mcVarT, (r) obj, (b) obj2);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function2() { // from class: g1.l8
                            public final Object invoke(Object obj, Object obj2) {
                                return Function0.u(mcVarT, (r) obj, (b) obj2);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierE6 = androidx.compose.material3.internal.b.e(modifierThen5, xVarH5, j1Var5, (Function2) objO);
                    v0 draggableState6 = mcVarT.h().getDraggableState();
                    if (z9) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    boolean z117 = mcVarT.h().z();
                    if ((i29 & 57344) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composerD.O();
                    if (z12) {
                        objO2 = new j(function1, null);
                        composerD.I(objO2);
                    } else {
                        objO2 = new j(function1, null);
                        composerD.I(objO2);
                    }
                    Modifier modifierI6 = C0334u0.i(modifierE6, draggableState6, j1Var5, z11, null, z117, null, (Function3) objO2, false, 168, null);
                    zChanged = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.m8
                            public final Object invoke(Object obj) {
                                return Function0.w(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.m8
                            public final Object invoke(Object obj) {
                                return Function0.w(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierD6 = x3.d(u.f(modifierI6, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
                    if (i31 <= 1048576) {
                    }
                    if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    z14 = z17 | z13;
                    objO4 = composerD.O();
                    if (z14) {
                        objO4 = new Function1() { // from class: g1.n8
                            public final Object invoke(Object obj) {
                                return Function0.x(mcVarT, bVar, (x0) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.n8
                            public final Object invoke(Object obj) {
                                return Function0.x(mcVarT, bVar, (x0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    mc mcVar8 = mcVarT;
                    boolean z118 = z9;
                    Function2<? super Composer, ? super Integer, ? extends s3> function18 = function7;
                    Function2<? super Composer, ? super Integer, Unit> function19 = function2B;
                    int i316 = i315 << 6;
                    x1 x1Var18 = x1Var3;
                    long j18 = jG;
                    pd.c(q0.e(w0.a(modifierD6, (Function1) objO4), mcVarT), x1Var18, j12, j18, f15, 0.0f, null, s1.v.e(728743275, true, new k(function18, bVar, mcVar8, function19, function4, function0, p0Var2, z118), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i316 & 896) | (i316 & 7168) | (57344 & i316), 96);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z8 = z118;
                    mcVar2 = mcVar8;
                    function5 = function19;
                    x1Var2 = x1Var18;
                    f9 = f15;
                    composer2 = composerD;
                    f8 = f10;
                    function6 = function18;
                    j9 = j18;
                    modifier3 = modifier118;
                    j10 = j12;
                } else {
                    composerD.r();
                    z8 = z6;
                    j9 = j7;
                    function5 = function2;
                    f8 = fK;
                    mcVar2 = mcVarT;
                    modifier3 = modifier2;
                    composer2 = composerD;
                    x1Var2 = x1Var;
                    j10 = j6;
                    f9 = f7;
                    function6 = function3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.o8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.y(uVar, bVar, p0Var, function0, function1, modifier3, mcVar2, f8, z8, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 196608;
            if ((i19 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerD.g(z7, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        mcVarT = T(false, null, composerD, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = n0.f14093a.k();
                    }
                    if (i17 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = n0.f14093a.h(composerD, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = n0.f14093a.f(composerD, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = d2.g(jF, composerD, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = n0.f14093a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = f2.f13201a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        Modifier modifier119 = modifier2;
                        i29 = i28;
                        modifier4 = modifier119;
                        x1 x1Var19 = x1VarH;
                        function7 = i.f12672a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var19;
                        i30 = i27 & (-57345);
                    } else {
                        Modifier modifier1110 = modifier2;
                        i29 = i28;
                        modifier4 = modifier1110;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        mcVarT = T(false, null, composerD, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = n0.f14093a.k();
                    }
                    if (i17 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = n0.f14093a.h(composerD, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = n0.f14093a.f(composerD, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = d2.g(jF, composerD, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = n0.f14093a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = f2.f13201a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        Modifier modifier1111 = modifier2;
                        i29 = i28;
                        modifier4 = modifier1111;
                        x1 x1Var110 = x1VarH;
                        function7 = i.f12672a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var110;
                        i30 = i27 & (-57345);
                    } else {
                        Modifier modifier1112 = modifier2;
                        i29 = i28;
                        modifier4 = modifier1112;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                }
                composerD.J();
                float f16 = fG;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                }
                a2.Companion companion11 = a2.INSTANCE;
                strB = b2.b(a2.a(ra.f14691e), composerD, 0);
                Modifier modifier1113 = modifier4;
                int i317 = i30;
                Modifier modifierH6 = g3.h(g3.y(uVar.k(modifier4, y1.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                if (z9) {
                    composerD.v(-1582035383);
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                    }
                    objO5 = composerD.O();
                    if (z15) {
                        objO5 = hc.f(mcVarT, j1.Vertical, function1);
                        composerD.I(objO5);
                    } else {
                        objO5 = hc.f(mcVarT, j1.Vertical, function1);
                        composerD.I(objO5);
                    }
                    modifierB = androidx.compose.ui.input.nestedscroll.a.b(companion12, (p2.a) objO5, null, 2, null);
                    composerD.t();
                } else {
                    composerD.v(-1582020872);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                Modifier modifierThen6 = modifierH6.then(modifierB);
                x<oc> xVarH6 = mcVarT.h();
                j1 j1Var6 = j1.Vertical;
                i31 = (i29 & 3670016) ^ 1572864;
                if (i31 > 1048576) {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                objO = composerD.O();
                if (z10) {
                    objO = new Function2() { // from class: g1.l8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.u(mcVarT, (r) obj, (b) obj2);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function2() { // from class: g1.l8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.u(mcVarT, (r) obj, (b) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE7 = androidx.compose.material3.internal.b.e(modifierThen6, xVarH6, j1Var6, (Function2) objO);
                v0 draggableState7 = mcVarT.h().getDraggableState();
                if (z9) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                boolean z119 = mcVarT.h().z();
                if ((i29 & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO2 = composerD.O();
                if (z12) {
                    objO2 = new j(function1, null);
                    composerD.I(objO2);
                } else {
                    objO2 = new j(function1, null);
                    composerD.I(objO2);
                }
                Modifier modifierI7 = C0334u0.i(modifierE7, draggableState7, j1Var6, z11, null, z119, null, (Function3) objO2, false, 168, null);
                zChanged = composerD.changed(strB);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.m8
                        public final Object invoke(Object obj) {
                            return Function0.w(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.m8
                        public final Object invoke(Object obj) {
                            return Function0.w(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierD7 = x3.d(u.f(modifierI7, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
                if (i31 <= 1048576) {
                }
                if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                z14 = z17 | z13;
                objO4 = composerD.O();
                if (z14) {
                    objO4 = new Function1() { // from class: g1.n8
                        public final Object invoke(Object obj) {
                            return Function0.x(mcVarT, bVar, (x0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.n8
                        public final Object invoke(Object obj) {
                            return Function0.x(mcVarT, bVar, (x0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                mc mcVar9 = mcVarT;
                boolean z1110 = z9;
                Function2<? super Composer, ? super Integer, ? extends s3> function110 = function7;
                Function2<? super Composer, ? super Integer, Unit> function111 = function2B;
                int i318 = i317 << 6;
                x1 x1Var111 = x1Var3;
                long j19 = jG;
                pd.c(q0.e(w0.a(modifierD7, (Function1) objO4), mcVarT), x1Var111, j12, j19, f16, 0.0f, null, s1.v.e(728743275, true, new k(function110, bVar, mcVar9, function111, function4, function0, p0Var2, z1110), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i318 & 896) | (i318 & 7168) | (57344 & i318), 96);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z8 = z1110;
                mcVar2 = mcVar9;
                function5 = function111;
                x1Var2 = x1Var111;
                f9 = f16;
                composer2 = composerD;
                f8 = f10;
                function6 = function110;
                j9 = j19;
                modifier3 = modifier1113;
                j10 = j12;
            } else {
                composerD.r();
                z8 = z6;
                j9 = j7;
                function5 = function2;
                f8 = fK;
                mcVar2 = mcVarT;
                modifier3 = modifier2;
                composer2 = composerD;
                x1Var2 = x1Var;
                j10 = j6;
                f9 = f7;
                function6 = function3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.o8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.y(uVar, bVar, p0Var, function0, function1, modifier3, mcVar2, f8, z8, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        i11 = 8192;
        if ((i8 & 8) != 0) {
            i9 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (composerD.R(function1)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i9 |= i12;
        }
        i13 = i8 & 16;
        if (i13 != 0) {
            i9 |= 196608;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i6 & 196608) == 0) {
                if (composerD.changed(modifier2)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i9 |= i14;
            }
        }
        if ((i6 & 1572864) == 0) {
            mcVarT = mcVar;
            if ((i8 & 32) == 0) {
                i33 = 524288;
            } else {
                i33 = 524288;
            }
            i9 |= i33;
        } else {
            mcVarT = mcVar;
        }
        i15 = i8 & 64;
        if (i15 != 0) {
            i9 |= 12582912;
            fK = f6;
        } else {
            fK = f6;
            if ((i6 & 12582912) == 0) {
                if (composerD.x(fK)) {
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
            if (composerD.w(z6)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i9 |= i18;
        }
        if ((i6 & 805306368) != 0) {
            i9 |= ((i8 & 256) == 0 || !composerD.changed(x1Var)) ? 268435456 : 536870912;
        }
        if ((i7 & 6) == 0) {
            if ((i8 & 512) == 0) {
                i19 = i9;
                if (composerD.A(j6)) {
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
            if (composerD.x(f7)) {
                i24 = 256;
            } else {
                i24 = 128;
            }
            i23 = i21 | i24;
        } else {
            i23 = i21;
        }
        i25 = i8 & 4096;
        if (i25 != 0) {
            i27 = i23 | 3072;
        } else {
            i26 = i23;
            if ((i7 & 3072) == 0) {
                i27 = i26 | (composerD.R(function2) ? 2048 : 1024);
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
                i27 |= composerD.R(function4) ? 131072 : 65536;
            }
            if ((i19 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerD.g(z7, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        mcVarT = T(false, null, composerD, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = n0.f14093a.k();
                    }
                    if (i17 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = n0.f14093a.h(composerD, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = n0.f14093a.f(composerD, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = d2.g(jF, composerD, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = n0.f14093a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = f2.f13201a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        Modifier modifier1114 = modifier2;
                        i29 = i28;
                        modifier4 = modifier1114;
                        x1 x1Var112 = x1VarH;
                        function7 = i.f12672a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var112;
                        i30 = i27 & (-57345);
                    } else {
                        Modifier modifier1115 = modifier2;
                        i29 = i28;
                        modifier4 = modifier1115;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i8 & 32) != 0) {
                        mcVarT = T(false, null, composerD, 0, 3);
                        i28 = i19 & (-3670017);
                    }
                    if (i15 != 0) {
                        i28 = i19;
                        fK = n0.f14093a.k();
                    }
                    if (i17 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if ((i8 & 256) != 0) {
                        x1VarH = n0.f14093a.h(composerD, 6);
                        i28 &= -1879048193;
                    } else {
                        x1VarH = x1Var;
                    }
                    if ((i8 & 512) != 0) {
                        i27 &= -15;
                        jF = n0.f14093a.f(composerD, 6);
                    } else {
                        jF = j6;
                    }
                    if ((i8 & 1024) != 0) {
                        jG = d2.g(jF, composerD, i27 & 14);
                        i27 &= -113;
                    } else {
                        jG = j7;
                    }
                    if (i22 != 0) {
                        fG = n0.f14093a.g();
                    } else {
                        fG = f7;
                    }
                    if (i25 != 0) {
                        function2B = f2.f13201a.b();
                    } else {
                        function2B = function2;
                    }
                    if ((i8 & 8192) != 0) {
                        Modifier modifier1116 = modifier2;
                        i29 = i28;
                        modifier4 = modifier1116;
                        x1 x1Var113 = x1VarH;
                        function7 = i.f12672a;
                        f10 = fK;
                        j11 = jF;
                        x1Var3 = x1Var113;
                        i30 = i27 & (-57345);
                    } else {
                        Modifier modifier1117 = modifier2;
                        i29 = i28;
                        modifier4 = modifier1117;
                        f10 = fK;
                        i30 = i27;
                        j11 = jF;
                        x1Var3 = x1VarH;
                        function7 = function3;
                    }
                }
                composerD.J();
                float f17 = fG;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                }
                a2.Companion companion13 = a2.INSTANCE;
                strB = b2.b(a2.a(ra.f14691e), composerD, 0);
                Modifier modifier1118 = modifier4;
                int i319 = i30;
                Modifier modifierH7 = g3.h(g3.y(uVar.k(modifier4, y1.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
                if (z9) {
                    composerD.v(-1582035383);
                    Modifier.Companion companion14 = Modifier.INSTANCE;
                    if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                    }
                    objO5 = composerD.O();
                    if (z15) {
                        objO5 = hc.f(mcVarT, j1.Vertical, function1);
                        composerD.I(objO5);
                    } else {
                        objO5 = hc.f(mcVarT, j1.Vertical, function1);
                        composerD.I(objO5);
                    }
                    modifierB = androidx.compose.ui.input.nestedscroll.a.b(companion14, (p2.a) objO5, null, 2, null);
                    composerD.t();
                } else {
                    composerD.v(-1582020872);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                Modifier modifierThen7 = modifierH7.then(modifierB);
                x<oc> xVarH7 = mcVarT.h();
                j1 j1Var7 = j1.Vertical;
                i31 = (i29 & 3670016) ^ 1572864;
                if (i31 > 1048576) {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    j12 = j11;
                    if ((i29 & 1572864) != 1048576) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                objO = composerD.O();
                if (z10) {
                    objO = new Function2() { // from class: g1.l8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.u(mcVarT, (r) obj, (b) obj2);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function2() { // from class: g1.l8
                        public final Object invoke(Object obj, Object obj2) {
                            return Function0.u(mcVarT, (r) obj, (b) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE8 = androidx.compose.material3.internal.b.e(modifierThen7, xVarH7, j1Var7, (Function2) objO);
                v0 draggableState8 = mcVarT.h().getDraggableState();
                if (z9) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                boolean z1111 = mcVarT.h().z();
                if ((i29 & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO2 = composerD.O();
                if (z12) {
                    objO2 = new j(function1, null);
                    composerD.I(objO2);
                } else {
                    objO2 = new j(function1, null);
                    composerD.I(objO2);
                }
                Modifier modifierI8 = C0334u0.i(modifierE8, draggableState8, j1Var7, z11, null, z1111, null, (Function3) objO2, false, 168, null);
                zChanged = composerD.changed(strB);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.m8
                        public final Object invoke(Object obj) {
                            return Function0.w(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.m8
                        public final Object invoke(Object obj) {
                            return Function0.w(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierD8 = x3.d(u.f(modifierI8, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
                if (i31 <= 1048576) {
                }
                if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                z14 = z17 | z13;
                objO4 = composerD.O();
                if (z14) {
                    objO4 = new Function1() { // from class: g1.n8
                        public final Object invoke(Object obj) {
                            return Function0.x(mcVarT, bVar, (x0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.n8
                        public final Object invoke(Object obj) {
                            return Function0.x(mcVarT, bVar, (x0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                mc mcVar10 = mcVarT;
                boolean z1112 = z9;
                Function2<? super Composer, ? super Integer, ? extends s3> function112 = function7;
                Function2<? super Composer, ? super Integer, Unit> function113 = function2B;
                int i3110 = i319 << 6;
                x1 x1Var114 = x1Var3;
                long j110 = jG;
                pd.c(q0.e(w0.a(modifierD8, (Function1) objO4), mcVarT), x1Var114, j12, j110, f17, 0.0f, null, s1.v.e(728743275, true, new k(function112, bVar, mcVar10, function113, function4, function0, p0Var2, z1112), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i3110 & 896) | (i3110 & 7168) | (57344 & i3110), 96);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z8 = z1112;
                mcVar2 = mcVar10;
                function5 = function113;
                x1Var2 = x1Var114;
                f9 = f17;
                composer2 = composerD;
                f8 = f10;
                function6 = function112;
                j9 = j110;
                modifier3 = modifier1118;
                j10 = j12;
            } else {
                composerD.r();
                z8 = z6;
                j9 = j7;
                function5 = function2;
                f8 = fK;
                mcVar2 = mcVarT;
                modifier3 = modifier2;
                composer2 = composerD;
                x1Var2 = x1Var;
                j10 = j6;
                f9 = f7;
                function6 = function3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.o8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.y(uVar, bVar, p0Var, function0, function1, modifier3, mcVar2, f8, z8, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i27 |= 196608;
        if ((i19 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (composerD.g(z7, i19 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i8 & 32) != 0) {
                    mcVarT = T(false, null, composerD, 0, 3);
                    i28 = i19 & (-3670017);
                }
                if (i15 != 0) {
                    i28 = i19;
                    fK = n0.f14093a.k();
                }
                if (i17 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if ((i8 & 256) != 0) {
                    x1VarH = n0.f14093a.h(composerD, 6);
                    i28 &= -1879048193;
                } else {
                    x1VarH = x1Var;
                }
                if ((i8 & 512) != 0) {
                    i27 &= -15;
                    jF = n0.f14093a.f(composerD, 6);
                } else {
                    jF = j6;
                }
                if ((i8 & 1024) != 0) {
                    jG = d2.g(jF, composerD, i27 & 14);
                    i27 &= -113;
                } else {
                    jG = j7;
                }
                if (i22 != 0) {
                    fG = n0.f14093a.g();
                } else {
                    fG = f7;
                }
                if (i25 != 0) {
                    function2B = f2.f13201a.b();
                } else {
                    function2B = function2;
                }
                if ((i8 & 8192) != 0) {
                    Modifier modifier1119 = modifier2;
                    i29 = i28;
                    modifier4 = modifier1119;
                    x1 x1Var115 = x1VarH;
                    function7 = i.f12672a;
                    f10 = fK;
                    j11 = jF;
                    x1Var3 = x1Var115;
                    i30 = i27 & (-57345);
                } else {
                    Modifier modifier11110 = modifier2;
                    i29 = i28;
                    modifier4 = modifier11110;
                    f10 = fK;
                    i30 = i27;
                    j11 = jF;
                    x1Var3 = x1VarH;
                    function7 = function3;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i8 & 32) != 0) {
                    mcVarT = T(false, null, composerD, 0, 3);
                    i28 = i19 & (-3670017);
                }
                if (i15 != 0) {
                    i28 = i19;
                    fK = n0.f14093a.k();
                }
                if (i17 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if ((i8 & 256) != 0) {
                    x1VarH = n0.f14093a.h(composerD, 6);
                    i28 &= -1879048193;
                } else {
                    x1VarH = x1Var;
                }
                if ((i8 & 512) != 0) {
                    i27 &= -15;
                    jF = n0.f14093a.f(composerD, 6);
                } else {
                    jF = j6;
                }
                if ((i8 & 1024) != 0) {
                    jG = d2.g(jF, composerD, i27 & 14);
                    i27 &= -113;
                } else {
                    jG = j7;
                }
                if (i22 != 0) {
                    fG = n0.f14093a.g();
                } else {
                    fG = f7;
                }
                if (i25 != 0) {
                    function2B = f2.f13201a.b();
                } else {
                    function2B = function2;
                }
                if ((i8 & 8192) != 0) {
                    Modifier modifier11111 = modifier2;
                    i29 = i28;
                    modifier4 = modifier11111;
                    x1 x1Var116 = x1VarH;
                    function7 = i.f12672a;
                    f10 = fK;
                    j11 = jF;
                    x1Var3 = x1Var116;
                    i30 = i27 & (-57345);
                } else {
                    Modifier modifier11112 = modifier2;
                    i29 = i28;
                    modifier4 = modifier11112;
                    f10 = fK;
                    i30 = i27;
                    j11 = jF;
                    x1Var3 = x1VarH;
                    function7 = function3;
                }
            }
            composerD.J();
            float f18 = fG;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-37400432, i29, i30, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
            }
            a2.Companion companion15 = a2.INSTANCE;
            strB = b2.b(a2.a(ra.f14691e), composerD, 0);
            Modifier modifier11113 = modifier4;
            int i3111 = i30;
            Modifier modifierH8 = g3.h(g3.y(uVar.k(modifier4, y1.e.INSTANCE.m()), 0.0f, f10, 1, null), 0.0f, 1, null);
            if (z9) {
                composerD.v(-1582035383);
                Modifier.Companion companion16 = Modifier.INSTANCE;
                if (((i29 & 3670016) ^ 1572864) <= 1048576) {
                }
                objO5 = composerD.O();
                if (z15) {
                    objO5 = hc.f(mcVarT, j1.Vertical, function1);
                    composerD.I(objO5);
                } else {
                    objO5 = hc.f(mcVarT, j1.Vertical, function1);
                    composerD.I(objO5);
                }
                modifierB = androidx.compose.ui.input.nestedscroll.a.b(companion16, (p2.a) objO5, null, 2, null);
                composerD.t();
            } else {
                composerD.v(-1582020872);
                composerD.t();
                modifierB = Modifier.INSTANCE;
            }
            Modifier modifierThen8 = modifierH8.then(modifierB);
            x<oc> xVarH8 = mcVarT.h();
            j1 j1Var8 = j1.Vertical;
            i31 = (i29 & 3670016) ^ 1572864;
            if (i31 > 1048576) {
                j12 = j11;
                if ((i29 & 1572864) != 1048576) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                j12 = j11;
                if ((i29 & 1572864) != 1048576) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            objO = composerD.O();
            if (z10) {
                objO = new Function2() { // from class: g1.l8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.u(mcVarT, (r) obj, (b) obj2);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function2() { // from class: g1.l8
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.u(mcVarT, (r) obj, (b) obj2);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE9 = androidx.compose.material3.internal.b.e(modifierThen8, xVarH8, j1Var8, (Function2) objO);
            v0 draggableState9 = mcVarT.h().getDraggableState();
            if (z9) {
                z11 = false;
            } else {
                z11 = false;
            }
            boolean z1113 = mcVarT.h().z();
            if ((i29 & 57344) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            objO2 = composerD.O();
            if (z12) {
                objO2 = new j(function1, null);
                composerD.I(objO2);
            } else {
                objO2 = new j(function1, null);
                composerD.I(objO2);
            }
            Modifier modifierI9 = C0334u0.i(modifierE9, draggableState9, j1Var8, z11, null, z1113, null, (Function3) objO2, false, 168, null);
            zChanged = composerD.changed(strB);
            objO3 = composerD.O();
            if (zChanged) {
                objO3 = new Function1() { // from class: g1.m8
                    public final Object invoke(Object obj) {
                        return Function0.w(strB, (f0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: g1.m8
                    public final Object invoke(Object obj) {
                        return Function0.w(strB, (f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierD9 = x3.d(u.f(modifierI9, false, (Function1) objO3, 1, null), v3.b(0, RangesKt.coerceAtLeast((int) mcVarT.l(), 0), 0, 0, 13, null));
            if (i31 <= 1048576) {
            }
            if ((i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 32) {
                z13 = true;
            } else {
                z13 = true;
            }
            z14 = z17 | z13;
            objO4 = composerD.O();
            if (z14) {
                objO4 = new Function1() { // from class: g1.n8
                    public final Object invoke(Object obj) {
                        return Function0.x(mcVarT, bVar, (x0) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: g1.n8
                    public final Object invoke(Object obj) {
                        return Function0.x(mcVarT, bVar, (x0) obj);
                    }
                };
                composerD.I(objO4);
            }
            mc mcVar11 = mcVarT;
            boolean z1114 = z9;
            Function2<? super Composer, ? super Integer, ? extends s3> function114 = function7;
            Function2<? super Composer, ? super Integer, Unit> function115 = function2B;
            int i3112 = i3111 << 6;
            x1 x1Var117 = x1Var3;
            long j111 = jG;
            pd.c(q0.e(w0.a(modifierD9, (Function1) objO4), mcVarT), x1Var117, j12, j111, f18, 0.0f, null, s1.v.e(728743275, true, new k(function114, bVar, mcVar11, function115, function4, function0, p0Var2, z1114), composerD, 54), composerD, ((i29 >> 24) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (i3112 & 896) | (i3112 & 7168) | (57344 & i3112), 96);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z8 = z1114;
            mcVar2 = mcVar11;
            function5 = function115;
            x1Var2 = x1Var117;
            f9 = f18;
            composer2 = composerD;
            f8 = f10;
            function6 = function114;
            j9 = j111;
            modifier3 = modifier11113;
            j10 = j12;
        } else {
            composerD.r();
            z8 = z6;
            j9 = j7;
            function5 = function2;
            f8 = fK;
            mcVar2 = mcVarT;
            modifier3 = modifier2;
            composer2 = composerD;
            x1Var2 = x1Var;
            j10 = j6;
            f9 = f7;
            function6 = function3;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.o8
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.y(uVar, bVar, p0Var, function0, function1, modifier3, mcVar2, f8, z8, x1Var2, j10, j9, f9, function5, function6, function4, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Pair u(final mc mcVar, final r rVar, u3.b bVar) throws NoWhenBranchMatchedException {
        oc ocVar;
        final float fK = u3.b.k(bVar.getValue());
        e1 e1VarA = androidx.compose.material3.internal.b.a(new Function1() { // from class: g1.p8
            public final Object invoke(Object obj) {
                return Function0.v(fK, rVar, mcVar, (f1) obj);
            }
        });
        int i6 = m.f12702a[mcVar.h().y().ordinal()];
        if (i6 == 1) {
            ocVar = oc.Hidden;
        } else if (i6 == 2) {
            ocVar = oc.PartiallyExpanded;
            if (!e1VarA.d(ocVar)) {
                ocVar = oc.Expanded;
                if (!e1VarA.d(ocVar)) {
                    ocVar = oc.Hidden;
                }
            }
        } else {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ocVar = oc.Expanded;
            if (!e1VarA.d(ocVar)) {
                ocVar = oc.Hidden;
            }
        }
        return TuplesKt.to(e1VarA, ocVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(float f6, r rVar, mc mcVar, f1 f1Var) {
        f1Var.a(oc.Hidden, f6);
        if (((int) (rVar.getPackedValue() & 4294967295L)) > f6 / 2 && !mcVar.getSkipPartiallyExpanded()) {
            f1Var.a(oc.PartiallyExpanded, f6 / 2.0f);
        }
        if (((int) (rVar.getPackedValue() & 4294967295L)) != 0) {
            f1Var.a(oc.Expanded, Math.max(0.0f, f6 - ((int) (rVar.getPackedValue() & 4294967295L))));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(String str, f0 f0Var) {
        d0.k0(f0Var, str);
        d0.C0(f0Var, 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(mc mcVar, z.b bVar, x0 x0Var) {
        float fX = mcVar.h().x();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x0Var.getSize() & 4294967295L));
        if (!Float.isNaN(fX) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
            float fFloatValue = ((Number) bVar.m()).floatValue();
            x0Var.z(R(x0Var, fFloatValue));
            x0Var.E(S(x0Var, fFloatValue));
            x0Var.c0(g2.a(0.5f, (fX + fIntBitsToFloat) / fIntBitsToFloat));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.foundation.layout.u uVar, z.b bVar, p0 p0Var, kotlin.jvm.functions.Function0 function0, Function1 function1, Modifier modifier, mc mcVar, float f6, boolean z6, x1 x1Var, long j6, long j7, float f7, Function2 function2, Function2 function3, Function3 function4, int i6, int i7, int i8, Composer composer, int i9) {
        t(uVar, bVar, p0Var, function0, function1, modifier, mcVar, f6, z6, x1Var, j6, j7, f7, function2, function3, function4, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(mc mcVar, h0 h0Var, h0 h0Var2, h0 h0Var3) {
        mcVar.u(h0Var);
        mcVar.t(h0Var2);
        mcVar.s(h0Var3);
        return Unit.INSTANCE;
    }
}
