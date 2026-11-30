package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\"\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/OverscrollEffect;", "withoutVisualEffect", "(Landroidx/compose/foundation/OverscrollEffect;)Landroidx/compose/foundation/OverscrollEffect;", "withoutEventHandling", "Landroidx/compose/ui/e;", "overscrollEffect", "overscroll", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/OverscrollEffect;)Landroidx/compose/ui/e;", "rememberOverscrollEffect", "(Ln1/m;I)Landroidx/compose/foundation/OverscrollEffect;", "Ln1/w2;", "Landroidx/compose/foundation/y1;", "LocalOverscrollFactory", "Ln1/w2;", "getLocalOverscrollFactory", "()Ln1/w2;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverscroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,396:1\n75#2:397\n1282#3,6:398\n*S KotlinDebug\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n*L\n345#1:397\n346#1:398,6\n*E\n"})
public final class OverscrollKt {

    @NotNull
    private static final p008n1.w2<y1> LocalOverscrollFactory = p008n1.h0.i(new Function1() { // from class: androidx.compose.foundation.z1
        public final Object invoke(Object obj) {
            return f.b((p008n1.e0) obj);
        }
    });

    @NotNull
    public static final p008n1.w2<y1> getLocalOverscrollFactory() {
        return LocalOverscrollFactory;
    }

    @NotNull
    public static final androidx.compose.ui.e overscroll(@NotNull androidx.compose.ui.e eVar, @Nullable OverscrollEffect overscrollEffect) {
        androidx.compose.ui.e overscrollModifierElement;
        if (overscrollEffect == null || (overscrollModifierElement = overscrollEffect.getEffectModifier()) == null) {
            overscrollModifierElement = androidx.compose.ui.e.INSTANCE;
        }
        if (overscrollModifierElement == androidx.compose.ui.e.INSTANCE) {
            overscrollModifierElement = new OverscrollModifierElement(overscrollEffect);
        }
        return eVar.then(overscrollModifierElement);
    }

    @Nullable
    public static final OverscrollEffect rememberOverscrollEffect(@Nullable p008n1.m mVar, int i6) {
        mVar.s(282942128);
        if (p008n1.w.P()) {
            p008n1.w.Y(282942128, i6, -1, "androidx.compose.foundation.rememberOverscrollEffect (Overscroll.kt:343)");
        }
        y1 y1Var = (y1) mVar.l(LocalOverscrollFactory);
        if (y1Var == null) {
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return null;
        }
        boolean zChanged = mVar.changed(y1Var);
        Object objN = mVar.N();
        if (zChanged || objN == p008n1.m.INSTANCE.a()) {
            objN = y1Var.a();
            mVar.G(objN);
        }
        OverscrollEffect overscrollEffect = (OverscrollEffect) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        mVar.q();
        return overscrollEffect;
    }

    @NotNull
    public static final OverscrollEffect withoutEventHandling(@NotNull OverscrollEffect overscrollEffect) {
        return new c3(true, false, overscrollEffect);
    }

    @NotNull
    public static final OverscrollEffect withoutVisualEffect(@NotNull OverscrollEffect overscrollEffect) {
        return new c3(false, true, overscrollEffect);
    }
}
