package p002c0;

import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import e0.m;
import e2.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import p008k1.n3;
import u3.y;
import u3.z;

/* JADX INFO: renamed from: c0.u0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aÍ\u0001\u0010\u001f\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2>\b\u0002\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012¢\u0006\u0002\b\u001a2>\b\u0002\u0010\u001d\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012¢\u0006\u0002\b\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010!\u001a\u00020\u0001*\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0001*\u00020#2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\"\u001a\u0013\u0010%\u001a\u00020#*\u00020#H\u0002¢\u0006\u0004\b%\u0010&\"J\u0010)\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012¢\u0006\u0002\b\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\"J\u0010*\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012¢\u0006\u0002\b\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(¨\u0006+"}, d2 = {"Lkotlin/Function1;", "", "", "onDelta", "Lc0/v0;", "b", "(Lkotlin/jvm/functions/Function1;)Lc0/v0;", "j", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lc0/v0;", "Landroidx/compose/ui/Modifier;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "", "enabled", "Le0/m;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lkotlinx/coroutines/p0;", "Le2/e;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "onDragStarted", "velocity", "onDragStopped", "reverseDirection", "h", "(Landroidx/compose/ui/Modifier;Lc0/v0;Lc0/j1;ZLe0/m;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)Landroidx/compose/ui/Modifier;", "l", "(JLc0/j1;)F", "Lu3/y;", "m", "n", "(J)J", "a", "Lkotlin/jvm/functions/Function3;", "NoOpOnDragStarted", "NoOpOnDragStopped", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DraggableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,671:1\n1282#2,6:672\n69#3:678\n65#3:681\n70#4:679\n60#4:682\n22#5:680\n*S KotlinDebug\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DraggableKt\n*L\n133#1:672,6\n661#1:678\n661#1:681\n661#1:679\n661#1:682\n661#1:680\n*E\n"})
public final class C0334u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function3<p0, e, Continuation<? super Unit>, Object> f10439a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function3<p0, Float, Continuation<? super Unit>, Object> f10440b = new b(null);

    /* JADX INFO: renamed from: c0.u0$a */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Le2/e;", "it", "", "<anonymous>", "(Lkotlinx/coroutines/p0;Le2/e;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1", f = "Draggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function3<p0, e, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10441j;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public final Object a(p0 p0Var, long j6, Continuation<? super Unit> continuation) {
            return new a(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((p0) obj, ((e) obj2).getPackedValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10441j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: c0.u0$b */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1", f = "Draggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10442j;

        b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        public final Object a(p0 p0Var, float f6, Continuation<? super Unit> continuation) {
            return new b(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((p0) obj, ((Number) obj2).floatValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10442j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    public static final v0 b(Function1<? super Float, Unit> function1) {
        return new y(function1);
    }

    public static final Modifier h(Modifier modifier, v0 v0Var, j1 j1Var, boolean z6, m mVar, boolean z7, Function3<? super p0, ? super e, ? super Continuation<? super Unit>, ? extends Object> function3, Function3<? super p0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function4, boolean z8) {
        return modifier.then(new DraggableElement(v0Var, j1Var, z6, mVar, z7, function3, function4, z8));
    }

    public static /* synthetic */ Modifier i(Modifier modifier, v0 v0Var, j1 j1Var, boolean z6, m mVar, boolean z7, Function3 function3, Function3 function4, boolean z8, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        boolean z9 = z6;
        if ((i6 & 8) != 0) {
            mVar = null;
        }
        return h(modifier, v0Var, j1Var, z9, mVar, (i6 & 16) != 0 ? false : z7, (i6 & 32) != 0 ? f10439a : function3, (i6 & 64) != 0 ? f10440b : function4, (i6 & 128) != 0 ? false : z8);
    }

    public static final v0 j(Function1<? super Float, Unit> function1, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-183245213, i6, -1, "androidx.compose.foundation.gestures.rememberDraggableState (Draggable.kt:130)");
        }
        final n3 n3VarO = d0.o(function1, composer, i6 & 14);
        Object objO = composer.O();
        if (objO == Composer.INSTANCE.a()) {
            objO = b(new Function1() { // from class: c0.t0
                public final Object invoke(Object obj) {
                    return C0334u0.k(n3VarO, ((Float) obj).floatValue());
                }
            });
            composer.I(objO);
        }
        v0 v0Var = (v0) objO;
        if (d.P()) {
            d.X();
        }
        return v0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(n3 n3Var, float f6) {
        ((Function1) n3Var.getValue()).invoke(Float.valueOf(f6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l(long j6, j1 j1Var) {
        return Float.intBitsToFloat((int) (j1Var == j1.Vertical ? j6 & 4294967295L : j6 >> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float m(long j6, j1 j1Var) {
        return j1Var == j1.Vertical ? y.i(j6) : y.h(j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(long j6) {
        return z.a(Float.isNaN(y.h(j6)) ? 0.0f : y.h(j6), Float.isNaN(y.i(j6)) ? 0.0f : y.i(j6));
    }
}
