package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a;\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0015\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0017\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a7\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/e;", "Lx3/h;", "start", "top", "end", "bottom", "q", "(Landroidx/compose/ui/e;FFFF)Landroidx/compose/ui/e;", "horizontal", "vertical", "o", "(Landroidx/compose/ui/e;FF)Landroidx/compose/ui/e;", "all", "n", "(Landroidx/compose/ui/e;F)Landroidx/compose/ui/e;", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "l", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;)Landroidx/compose/ui/e;", "Lx3/t;", "layoutDirection", "k", "(Landroidx/compose/foundation/layout/s2;Lx3/t;)F", "j", "e", "(F)Landroidx/compose/foundation/layout/s2;", "f", "(FF)Landroidx/compose/foundation/layout/s2;", "h", "(FFFF)Landroidx/compose/foundation/layout/s2;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,477:1\n113#2:478\n113#2:479\n113#2:480\n113#2:481\n113#2:482\n113#2:483\n113#2:484\n113#2:485\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt\n*L\n53#1:478\n83#1:479\n162#1:480\n279#1:481\n289#1:482\n290#1:483\n291#1:484\n292#1:485\n*E\n"})
public final class p2 {
    @NotNull
    public static final s2 e(float f6) {
        return new PaddingValues(f6, f6, f6, f6, null);
    }

    @NotNull
    public static final s2 f(float f6, float f7) {
        return new PaddingValues(f6, f7, f6, f7, null);
    }

    public static /* synthetic */ s2 g(float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.h(0);
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.h(0);
        }
        return f(f6, f7);
    }

    @NotNull
    public static final s2 h(float f6, float f7, float f8, float f9) {
        return new PaddingValues(f6, f7, f8, f9, null);
    }

    public static /* synthetic */ s2 i(float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.h(0);
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.h(0);
        }
        if ((i6 & 4) != 0) {
            f8 = x3.h.h(0);
        }
        if ((i6 & 8) != 0) {
            f9 = x3.h.h(0);
        }
        return h(f6, f7, f8, f9);
    }

    public static final float j(@NotNull s2 s2Var, @NotNull x3.t tVar) {
        return tVar == x3.t.Ltr ? s2Var.b(tVar) : s2Var.c(tVar);
    }

    public static final float k(@NotNull s2 s2Var, @NotNull x3.t tVar) {
        return tVar == x3.t.Ltr ? s2Var.c(tVar) : s2Var.b(tVar);
    }

    @NotNull
    public static final androidx.compose.ui.e l(@NotNull androidx.compose.ui.e eVar, @NotNull final s2 s2Var) {
        return eVar.then(new PaddingValuesElement(s2Var, new Function1() { // from class: androidx.compose.foundation.layout.m2
            public final Object invoke(Object obj) {
                return p2.m(s2Var, (androidx.compose.ui.platform.y1) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(s2 s2Var, androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("padding");
        y1Var.getProperties().a("paddingValues", s2Var);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final androidx.compose.ui.e n(@NotNull androidx.compose.ui.e eVar, final float f6) {
        return eVar.then(new PaddingElement(f6, f6, f6, f6, true, new Function1() { // from class: androidx.compose.foundation.layout.o2
            public final Object invoke(Object obj) {
                return p2.s(f6, (androidx.compose.ui.platform.y1) obj);
            }
        }, null));
    }

    @NotNull
    public static final androidx.compose.ui.e o(@NotNull androidx.compose.ui.e eVar, final float f6, final float f7) {
        return eVar.then(new PaddingElement(f6, f7, f6, f7, true, new Function1() { // from class: androidx.compose.foundation.layout.n2
            public final Object invoke(Object obj) {
                return p2.t(f6, f7, (androidx.compose.ui.platform.y1) obj);
            }
        }, null));
    }

    public static /* synthetic */ androidx.compose.ui.e p(androidx.compose.ui.e eVar, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.h(0);
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.h(0);
        }
        return o(eVar, f6, f7);
    }

    @NotNull
    public static final androidx.compose.ui.e q(@NotNull androidx.compose.ui.e eVar, final float f6, final float f7, final float f8, final float f9) {
        return eVar.then(new PaddingElement(f6, f7, f8, f9, true, new Function1() { // from class: androidx.compose.foundation.layout.l2
            public final Object invoke(Object obj) {
                return p2.u(f6, f7, f8, f9, (androidx.compose.ui.platform.y1) obj);
            }
        }, null));
    }

    public static /* synthetic */ androidx.compose.ui.e r(androidx.compose.ui.e eVar, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.h(0);
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.h(0);
        }
        if ((i6 & 4) != 0) {
            f8 = x3.h.h(0);
        }
        if ((i6 & 8) != 0) {
            f9 = x3.h.h(0);
        }
        return q(eVar, f6, f7, f8, f9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(float f6, androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("padding");
        y1Var.e(x3.h.e(f6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(float f6, float f7, androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("padding");
        y1Var.getProperties().a("horizontal", x3.h.e(f6));
        y1Var.getProperties().a("vertical", x3.h.e(f7));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(float f6, float f7, float f8, float f9, androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("padding");
        y1Var.getProperties().a("start", x3.h.e(f6));
        y1Var.getProperties().a("top", x3.h.e(f7));
        y1Var.getProperties().a("end", x3.h.e(f8));
        y1Var.getProperties().a("bottom", x3.h.e(f9));
        return Unit.INSTANCE;
    }
}
