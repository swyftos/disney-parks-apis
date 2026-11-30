package p002c0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;

/* JADX INFO: renamed from: c0.a2, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "", "consumeScrollDelta", "Lc0/y1;", "b", "(Lkotlin/jvm/functions/Function1;)Lc0/y1;", "c", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lc0/y1;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollableState.kt\nandroidx/compose/foundation/gestures/ScrollableStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,221:1\n1282#2,6:222\n*S KotlinDebug\n*F\n+ 1 ScrollableState.kt\nandroidx/compose/foundation/gestures/ScrollableStateKt\n*L\n162#1:222,6\n*E\n"})
public final class Function1 {
    public static final y1 b(kotlin.jvm.functions.Function1<? super Float, Float> function1) {
        return new b0(function1);
    }

    public static final y1 c(kotlin.jvm.functions.Function1<? super Float, Float> function1, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-180460798, i6, -1, "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:159)");
        }
        final n3 n3VarO = d0.o(function1, composer, i6 & 14);
        Object objO = composer.O();
        if (objO == Composer.INSTANCE.a()) {
            objO = b(new kotlin.jvm.functions.Function1() { // from class: c0.z1
                public final Object invoke(Object obj) {
                    return Float.valueOf(Function1.d(n3VarO, ((Float) obj).floatValue()));
                }
            });
            composer.I(objO);
        }
        y1 y1Var = (y1) objO;
        if (d.P()) {
            d.X();
        }
        return y1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(n3 n3Var, float f6) {
        return ((Number) ((kotlin.jvm.functions.Function1) n3Var.getValue()).invoke(Float.valueOf(f6))).floatValue();
    }
}
