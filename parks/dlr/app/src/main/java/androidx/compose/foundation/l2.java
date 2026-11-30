package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\r\u001aQ\u0010\u0014\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"", "initial", "Landroidx/compose/foundation/w2;", "d", "(ILn1/m;II)Landroidx/compose/foundation/w2;", "Landroidx/compose/ui/e;", "state", "", "enabled", "Ld0/w0;", "flingBehavior", "reverseScrolling", "h", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/w2;ZLd0/w0;Z)Landroidx/compose/ui/e;", "b", "isScrollable", "isVertical", "useLocalOverscrollFactory", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "f", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/w2;ZLd0/w0;ZZZLandroidx/compose/foundation/OverscrollEffect;)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,485:1\n1282#2,6:486\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n*L\n70#1:486,6\n*E\n"})
public final class l2 {
    @NotNull
    public static final androidx.compose.ui.e b(@NotNull androidx.compose.ui.e eVar, @NotNull w2 w2Var, boolean z5, @Nullable p001d0.w0 w0Var, boolean z6) {
        return g(eVar, w2Var, z6, w0Var, z5, false, true, null, 64, null);
    }

    public static /* synthetic */ androidx.compose.ui.e c(androidx.compose.ui.e eVar, w2 w2Var, boolean z5, p001d0.w0 w0Var, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        if ((i6 & 4) != 0) {
            w0Var = null;
        }
        if ((i6 & 8) != 0) {
            z6 = false;
        }
        return b(eVar, w2Var, z5, w0Var, z6);
    }

    @NotNull
    public static final w2 d(final int i6, @Nullable p008n1.m mVar, int i7, int i8) {
        boolean z5 = true;
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(-1464256199, i7, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:68)");
        }
        Object[] objArr = new Object[0];
        x1.z<w2, ?> zVarA = w2.INSTANCE.a();
        if ((((i7 & 14) ^ 6) <= 4 || !mVar.w(i6)) && (i7 & 6) != 4) {
            z5 = false;
        }
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            objN = new Function0() { // from class: androidx.compose.foundation.k2
                public final Object invoke() {
                    return l2.e(i6);
                }
            };
            mVar.G(objN);
        }
        w2 w2Var = (w2) x1.h.i(objArr, zVarA, (Function0) objN, mVar, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return w2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2 e(int i6) {
        return new w2(i6);
    }

    private static final androidx.compose.ui.e f(androidx.compose.ui.e eVar, w2 w2Var, boolean z5, p001d0.w0 w0Var, boolean z6, boolean z7, boolean z8, OverscrollEffect overscrollEffect) {
        return x2.a(eVar, w2Var, z7 ? p001d0.j1.Vertical : p001d0.j1.Horizontal, z6, z5, w0Var, w2Var.getInternalInteractionSource(), z8, overscrollEffect, (256 & 256) != 0 ? null : null).then(new ScrollingLayoutElement(w2Var, z5, z7));
    }

    static /* synthetic */ androidx.compose.ui.e g(androidx.compose.ui.e eVar, w2 w2Var, boolean z5, p001d0.w0 w0Var, boolean z6, boolean z7, boolean z8, OverscrollEffect overscrollEffect, int i6, Object obj) {
        return f(eVar, w2Var, z5, w0Var, z6, z7, z8, (i6 & 64) != 0 ? null : overscrollEffect);
    }

    @NotNull
    public static final androidx.compose.ui.e h(@NotNull androidx.compose.ui.e eVar, @NotNull w2 w2Var, boolean z5, @Nullable p001d0.w0 w0Var, boolean z6) {
        return g(eVar, w2Var, z6, w0Var, z5, true, true, null, 64, null);
    }

    public static /* synthetic */ androidx.compose.ui.e i(androidx.compose.ui.e eVar, w2 w2Var, boolean z5, p001d0.w0 w0Var, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        if ((i6 & 4) != 0) {
            w0Var = null;
        }
        if ((i6 & 8) != 0) {
            z6 = false;
        }
        return h(eVar, w2Var, z5, w0Var, z6);
    }
}
