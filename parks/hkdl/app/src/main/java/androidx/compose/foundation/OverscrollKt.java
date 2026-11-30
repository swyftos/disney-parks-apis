package androidx.compose.foundation;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\"\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/OverscrollEffect;", "withoutVisualEffect", "(Landroidx/compose/foundation/OverscrollEffect;)Landroidx/compose/foundation/OverscrollEffect;", "withoutEventHandling", "Landroidx/compose/ui/Modifier;", "overscrollEffect", "overscroll", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/OverscrollEffect;)Landroidx/compose/ui/Modifier;", "rememberOverscrollEffect", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/OverscrollEffect;", "Lk1/g2;", "Landroidx/compose/foundation/y1;", "LocalOverscrollFactory", "Lk1/g2;", "getLocalOverscrollFactory", "()Lk1/g2;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverscroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,396:1\n75#2:397\n1282#3,6:398\n*S KotlinDebug\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n*L\n345#1:397\n346#1:398,6\n*E\n"})
public final class OverscrollKt {
    private static final p008k1.g2<y1> LocalOverscrollFactory = p008k1.b0.i(new Function1() { // from class: androidx.compose.foundation.z1
        public final Object invoke(Object obj) {
            return f.b((p008k1.y) obj);
        }
    });

    public static final p008k1.g2<y1> getLocalOverscrollFactory() {
        return LocalOverscrollFactory;
    }

    public static final Modifier overscroll(Modifier modifier, OverscrollEffect overscrollEffect) {
        Modifier overscrollModifierElement;
        if (overscrollEffect == null || (overscrollModifierElement = overscrollEffect.getEffectModifier()) == null) {
            overscrollModifierElement = Modifier.INSTANCE;
        }
        if (overscrollModifierElement == Modifier.INSTANCE) {
            overscrollModifierElement = new OverscrollModifierElement(overscrollEffect);
        }
        return modifier.then(overscrollModifierElement);
    }

    public static final OverscrollEffect rememberOverscrollEffect(Composer composer, int i6) {
        composer.v(282942128);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(282942128, i6, -1, "androidx.compose.foundation.rememberOverscrollEffect (Overscroll.kt:343)");
        }
        y1 y1Var = (y1) composer.p(LocalOverscrollFactory);
        if (y1Var == null) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return null;
        }
        boolean zChanged = composer.changed(y1Var);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = y1Var.a();
            composer.I(objO);
        }
        OverscrollEffect overscrollEffect = (OverscrollEffect) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return overscrollEffect;
    }

    public static final OverscrollEffect withoutEventHandling(OverscrollEffect overscrollEffect) {
        return new b3(true, false, overscrollEffect);
    }

    public static final OverscrollEffect withoutVisualEffect(OverscrollEffect overscrollEffect) {
        return new b3(false, true, overscrollEffect);
    }
}
