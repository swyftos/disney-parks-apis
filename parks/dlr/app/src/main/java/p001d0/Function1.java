package p001d0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.m;
import p008n1.v4;
import p008n1.w;

/* JADX INFO: renamed from: d0.b2, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "", "consumeScrollDelta", "Ld0/z1;", "b", "(Lkotlin/jvm/functions/Function1;)Ld0/z1;", "c", "(Lkotlin/jvm/functions/Function1;Ln1/m;I)Ld0/z1;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollableState.kt\nandroidx/compose/foundation/gestures/ScrollableStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,221:1\n1282#2,6:222\n*S KotlinDebug\n*F\n+ 1 ScrollableState.kt\nandroidx/compose/foundation/gestures/ScrollableStateKt\n*L\n162#1:222,6\n*E\n"})
public final class Function1 {
    @NotNull
    public static final z1 b(@NotNull kotlin.jvm.functions.Function1<? super Float, Float> function1) {
        return new b0(function1);
    }

    @NotNull
    public static final z1 c(@NotNull kotlin.jvm.functions.Function1<? super Float, Float> function1, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-180460798, i6, -1, "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:159)");
        }
        final v4 v4VarO = j4.o(function1, mVar, i6 & 14);
        Object objN = mVar.N();
        if (objN == m.INSTANCE.a()) {
            objN = b(new kotlin.jvm.functions.Function1() { // from class: d0.a2
                public final Object invoke(Object obj) {
                    return Float.valueOf(Function1.d(v4VarO, ((Float) obj).floatValue()));
                }
            });
            mVar.G(objN);
        }
        z1 z1Var = (z1) objN;
        if (w.P()) {
            w.X();
        }
        return z1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(v4 v4Var, float f6) {
        return ((Number) ((kotlin.jvm.functions.Function1) v4Var.getValue()).invoke(Float.valueOf(f6))).floatValue();
    }
}
