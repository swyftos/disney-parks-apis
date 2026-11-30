package i2;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import c0.j2;
import c0.y0;
import d3.j;
import e0.l;
import e0.m;
import e2.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pk0.a;
import q2.a0;
import q2.j0;
import q2.o;
import q2.p;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a!\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a4\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\b¢\u0006\u0002\b\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a:\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\b¢\u0006\u0002\b\tH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a \u0001\u0010\u001f\u001a\u00020\u0002*\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00062\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00062`\u0010\u001e\u001a\\\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00020\u0015H\u0080@¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010&\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0089\u0001\u0010*\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2`\u0010\u001e\u001a\\\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010,\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "", "onClick", "m", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "", "isVisible", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "visible", "p", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "condition", "o", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Lq2/j0;", "panZoomLock", "Lq2/o;", "predicate", "shouldConsume", "Lkotlin/Function4;", "Le2/e;", "Lkotlin/ParameterName;", "name", "centroid", "pan", "", "zoom", "rotation", "onGesture", "g", "(Lq2/j0;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpj0/e0;", "state", "event", "Lpj0/d0;", "transformDiff", "l", "(Lpj0/e0;Lq2/o;Lpj0/d0;)V", "j", "(Lq2/o;Lpj0/e0;)V", "k", "(Lpj0/e0;Lq2/o;Lpj0/d0;Lkotlin/jvm/functions/Function4;)V", "f", "(Lpj0/e0;Lq2/o;)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifierExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ModifierExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,170:1\n1869#2,2:171\n1282#3,6:173\n*S KotlinDebug\n*F\n+ 1 ModifierExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ModifierExtKt\n*L\n163#1:171,2\n31#1:173,6\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: pj0.q$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "", "<anonymous>", "(Lq2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ModifierExtKt$detectMultiplePointerTransformGestures$3", f = "ModifierExt.kt", i = {0, 0, 1, 1}, l = {88, 91}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "state", "$this$awaitEachGesture", "state"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nModifierExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ModifierExtKt$detectMultiplePointerTransformGestures$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1761#2,3:171\n1761#2,3:174\n*S KotlinDebug\n*F\n+ 1 ModifierExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ModifierExtKt$detectMultiplePointerTransformGestures$3\n*L\n95#1:171,3\n102#1:174,3\n*E\n"})
    static final class c extends RestrictedSuspendLambda implements Function2<q2.c, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        private /* synthetic */ Object l;
        final /* synthetic */ boolean m;
        final /* synthetic */ boolean n;
        final /* synthetic */ Function1<o, Boolean> o;
        final /* synthetic */ Function4<e, e, Float, Float, Unit> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z, boolean z2, Function1<? super o, Boolean> function1, Function4<? super e, ? super e, ? super Float, ? super Float, Unit> function4, Continuation<? super c> continuation) {
            super(2, continuation);
            this.m = z;
            this.n = z2;
            this.o = function1;
            this.p = function4;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(q2.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.m, this.n, this.o, this.p, continuation);
            cVar.l = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0097  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00da  */
        /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:48:0x00f2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:51:0x00a4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x00b2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:1: B:23:0x0091->B:53:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0074 -> B:17:0x0077). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:52:0x00b2
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 245
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: i2.q.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private static final void f(TransformGestureState transformGestureState, o oVar) {
        if (transformGestureState.getShouldConsume()) {
            for (a0 a0Var : oVar.c()) {
                if (p.k(a0Var)) {
                    a0Var.a();
                }
            }
        }
    }

    public static final Object g(j0 j0Var, boolean z, Function1<? super o, Boolean> function1, boolean z2, Function4<? super e, ? super e, ? super Float, ? super Float, Unit> function4, Continuation<? super Unit> continuation) {
        Object objD = y0.d(j0Var, new c(z2, z, function1, function4, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    public static /* synthetic */ Object h(j0 j0Var, boolean z, Function1 function1, boolean z2, Function4 function4, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: pj0.o
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(q.i((q2.o) obj2));
                }
            };
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        return g(j0Var, z, function1, z3, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "it");
        return true;
    }

    private static final void j(o oVar, TransformGestureState transformGestureState) {
        boolean z = false;
        float fC = j2.c(oVar, false);
        float fAbs = Math.abs(1 - transformGestureState.getZoom()) * fC;
        float fAbs2 = Math.abs(((transformGestureState.getRotation() * 3.1415927f) * fC) / 180.0f);
        float fK = e.k(transformGestureState.getPan());
        if (fAbs > transformGestureState.getTouchSlop() || fAbs2 > transformGestureState.getTouchSlop() || fK > transformGestureState.getTouchSlop()) {
            transformGestureState.k(true);
            if (transformGestureState.getPanZoomLock() && fAbs2 < transformGestureState.getTouchSlop()) {
                z = true;
            }
            transformGestureState.i(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(TransformGestureState transformGestureState, o oVar, TransformDiffState transformDiffState, Function4<? super e, ? super e, ? super Float, ? super Float, Unit> function4) {
        if (transformGestureState.getPastTouchSlop()) {
            long jB = j2.b(oVar, false);
            float rotationChange = transformGestureState.getLockedToPanZoom() ? 0.0f : transformDiffState.getRotationChange();
            if (rotationChange != 0.0f || transformDiffState.getZoomChange() != 1.0f || !e.j(transformDiffState.getPanChange(), e.b.c())) {
                function4.invoke(e.d(jB), e.d(transformDiffState.getPanChange()), Float.valueOf(transformDiffState.getZoomChange()), Float.valueOf(rotationChange));
            }
            f(transformGestureState, oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(TransformGestureState transformGestureState, o oVar, TransformDiffState transformDiffState) {
        if (transformGestureState.getPastTouchSlop()) {
            return;
        }
        transformGestureState.m(transformGestureState.getZoom() * transformDiffState.getZoomChange());
        transformGestureState.l(transformGestureState.getRotation() + transformDiffState.getRotationChange());
        transformGestureState.j(e.q(transformGestureState.getPan(), transformDiffState.getPanChange()));
        j(oVar, transformGestureState);
    }

    public static final Modifier m(Modifier modifier, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        return androidx.compose.ui.c.c(modifier, (Function1) null, new Function3() { // from class: pj0.n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return q.n(function0, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier n(Function0 function0, Modifier modifier, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "$this$composed");
        composer.v(853220621);
        if (d.P()) {
            d.Y(853220621, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.subtleClickable.<anonymous> (ModifierExt.kt:28)");
        }
        Object objO = composer.O();
        if (objO == Composer.a.a()) {
            objO = l.a();
            composer.I(objO);
        }
        Modifier modifierF = z.f(modifier, (m) objO, (e1) null, false, (String) null, (j) null, function0, 28, (Object) null);
        if (d.P()) {
            d.X();
        }
        composer.t();
        return modifierF;
    }

    public static final Modifier o(Modifier modifier, Function0<Boolean> function0, Function1<? super Modifier, ? extends Modifier> function1) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(function0, "condition");
        Intrinsics.checkNotNullParameter(function1, "visible");
        return modifier.then(((Boolean) function0.invoke()).booleanValue() ? (Modifier) function1.invoke(modifier) : g3.i(Modifier.a, a.f.a.a()));
    }

    public static final Modifier p(Modifier modifier, final boolean z, Function1<? super Modifier, ? extends Modifier> function1) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(function1, "visible");
        return o(modifier, new Function0() { // from class: pj0.p
            public final Object invoke() {
                return Boolean.valueOf(q.q(z));
            }
        }, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(boolean z) {
        return z;
    }
}
