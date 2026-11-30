package androidx.compose.foundation;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\r\u001aQ\u0010\u0014\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"", "initial", "Landroidx/compose/foundation/v2;", "d", "(ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/v2;", "Landroidx/compose/ui/Modifier;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "enabled", "Lc0/w0;", "flingBehavior", "reverseScrolling", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/v2;ZLc0/w0;Z)Landroidx/compose/ui/Modifier;", "b", "isScrollable", "isVertical", "useLocalOverscrollFactory", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "f", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/v2;ZLc0/w0;ZZZLandroidx/compose/foundation/OverscrollEffect;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,485:1\n1282#2,6:486\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n*L\n70#1:486,6\n*E\n"})
public final class k2 {
    public static final Modifier b(Modifier modifier, v2 v2Var, boolean z6, p002c0.w0 w0Var, boolean z7) {
        return g(modifier, v2Var, z7, w0Var, z6, false, true, null, 64, null);
    }

    public static /* synthetic */ Modifier c(Modifier modifier, v2 v2Var, boolean z6, p002c0.w0 w0Var, boolean z7, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = true;
        }
        if ((i6 & 4) != 0) {
            w0Var = null;
        }
        if ((i6 & 8) != 0) {
            z7 = false;
        }
        return b(modifier, v2Var, z6, w0Var, z7);
    }

    public static final v2 d(final int i6, Composer composer, int i7, int i8) {
        boolean z6 = true;
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1464256199, i7, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:68)");
        }
        Object[] objArr = new Object[0];
        u1.z<v2, ?> zVarA = v2.INSTANCE.a();
        if ((((i7 & 14) ^ 6) <= 4 || !composer.z(i6)) && (i7 & 6) != 4) {
            z6 = false;
        }
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            objO = new Function0() { // from class: androidx.compose.foundation.j2
                public final Object invoke() {
                    return k2.e(i6);
                }
            };
            composer.I(objO);
        }
        v2 v2Var = (v2) u1.h.i(objArr, zVarA, (Function0) objO, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return v2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v2 e(int i6) {
        return new v2(i6);
    }

    private static final Modifier f(Modifier modifier, v2 v2Var, boolean z6, p002c0.w0 w0Var, boolean z7, boolean z8, boolean z9, OverscrollEffect overscrollEffect) {
        return w2.a(modifier, v2Var, z8 ? p002c0.j1.Vertical : p002c0.j1.Horizontal, z7, z6, w0Var, v2Var.getInternalInteractionSource(), z9, overscrollEffect, (256 & 256) != 0 ? null : null).then(new ScrollingLayoutElement(v2Var, z6, z8));
    }

    static /* synthetic */ Modifier g(Modifier modifier, v2 v2Var, boolean z6, p002c0.w0 w0Var, boolean z7, boolean z8, boolean z9, OverscrollEffect overscrollEffect, int i6, Object obj) {
        return f(modifier, v2Var, z6, w0Var, z7, z8, z9, (i6 & 64) != 0 ? null : overscrollEffect);
    }

    public static final Modifier h(Modifier modifier, v2 v2Var, boolean z6, p002c0.w0 w0Var, boolean z7) {
        return g(modifier, v2Var, z7, w0Var, z6, true, true, null, 64, null);
    }

    public static /* synthetic */ Modifier i(Modifier modifier, v2 v2Var, boolean z6, p002c0.w0 w0Var, boolean z7, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = true;
        }
        if ((i6 & 4) != 0) {
            w0Var = null;
        }
        if ((i6 & 8) != 0) {
            z7 = false;
        }
        return h(modifier, v2Var, z6, w0Var, z7);
    }
}
