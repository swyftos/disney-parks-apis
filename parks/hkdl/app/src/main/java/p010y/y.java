package p010y;

import android.view.ViewConfiguration;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.g1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import z.a0;
import z.c0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"T", "Lz/a0;", "b", "(Landroidx/compose/runtime/Composer;I)Lz/a0;", "", "a", "F", "()F", "platformFlingScrollFriction", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSplineBasedFloatDecayAnimationSpec.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplineBasedFloatDecayAnimationSpec.android.kt\nandroidx/compose/animation/SplineBasedFloatDecayAnimationSpec_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,49:1\n75#2:50\n1282#3,6:51\n*S KotlinDebug\n*F\n+ 1 SplineBasedFloatDecayAnimationSpec.android.kt\nandroidx/compose/animation/SplineBasedFloatDecayAnimationSpec_androidKt\n*L\n44#1:50\n45#1:51,6\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f23583a = ViewConfiguration.getScrollFriction();

    public static final float a() {
        return f23583a;
    }

    public static final <T> a0<T> b(Composer composer, int i6) {
        if (d.P()) {
            d.Y(904445851, i6, -1, "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)");
        }
        u3.d dVar = (u3.d) composer.p(g1.f());
        boolean zX = composer.x(dVar.getDensity());
        Object objO = composer.O();
        if (zX || objO == Composer.INSTANCE.a()) {
            objO = c0.d(new x(dVar));
            composer.I(objO);
        }
        a0<T> a0Var = (a0) objO;
        if (d.P()) {
            d.X();
        }
        return a0Var;
    }
}
